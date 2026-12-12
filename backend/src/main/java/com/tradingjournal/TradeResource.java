package com.tradingjournal;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/trades")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TradeResource {

    @Inject
    TradeRepository repository;

    @GET
    public List<Trade> getAll(
            @QueryParam("profile") String profile,
            @QueryParam("fromDate") String fromDate,
            @QueryParam("toDate") String toDate) {
        java.time.LocalDate from = fromDate != null && !fromDate.isEmpty()
                ? java.time.LocalDate.parse(fromDate) : null;
        java.time.LocalDate to = toDate != null && !toDate.isEmpty()
                ? java.time.LocalDate.parse(toDate) : null;
        return repository.listAll(profile, from, to);
    }

    @GET
    @Path("/{id}")
    public Trade getSingle(@PathParam("id") Long id) {
        Trade entity = repository.findById(id);
        if (entity == null) {
            throw new WebApplicationException("Trade with id of " + id + " does not exist.", 404);
        }
        return entity;
    }

    @POST
    public Response create(Trade trade) {
        if (trade.id != null) {
            throw new WebApplicationException("Id was invalidly set on request.", 422);
        }
        repository.save(trade);
        return Response.ok(trade).status(201).build();
    }

    @PUT
    @Path("/{id}")
    public Trade update(@PathParam("id") Long id, Trade trade) {
        Trade entity = repository.findById(id);
        if (entity == null) {
            throw new WebApplicationException("Trade with id of " + id + " does not exist.", 404);
        }

        entity.entryDate = trade.entryDate;
        entity.exitDate = trade.exitDate;
        entity.optionsTradingAmount = trade.optionsTradingAmount;
        entity.requiredProfit = trade.requiredProfit;
        entity.interest = trade.interest;
        entity.actualProfit = trade.actualProfit;
        entity.totalProfit = trade.totalProfit;
        entity.percent = trade.percent;
        entity.mfTradingAmount = trade.mfTradingAmount;
        entity.pnl = trade.pnl;
        entity.mfProfit = trade.mfProfit;
        entity.profile = trade.profile;

        repository.update(entity);
        return entity;
    }
/*
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        Trade entity = repository.findById(id);
        if (entity == null) {
            throw new WebApplicationException("Trade with id of " + id + " does not exist.", 404);
        }
        repository.delete(id);
        return Response.status(204).build();
    }
*/
}
