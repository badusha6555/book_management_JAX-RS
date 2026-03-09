package com.badusha.resource;

import com.badusha.model.BookModel;
import com.badusha.service.BookService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookResource {

    private BookService service = new BookService();

    @GET
    public List<BookModel> getBooks() {
        return service.getAllBooks();
    }

    @GET
    @Path("/{id}")
    public BookModel getBook(@PathParam("id") int id) {
        return service.getBook(id);
    }

    @POST
    public Response createBook(BookModel book) {
        service.addBook(book);
        return Response.status(Response.Status.CREATED).entity(book).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateBook(@PathParam("id") int id, BookModel book) {
        BookModel updated = service.updateBook(book,id);
        if (updated == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteBook(@PathParam("id") int id) {
        boolean removed = service.deleteBook(id);
        if (!removed) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok().build();
    }
}