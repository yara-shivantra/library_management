package org.yash.resource;


import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.persistence.*;

import org.yash.entity.Book;
import org.yash.entity.Author;
import org.yash.util.JPAUtil;

import java.util.List;

@Path("/books")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BookResource {

    @GET @Path("/ping")
    @Produces(MediaType.TEXT_PLAIN)
    public String ping() {
        return "Books API is working!";
    }

    @POST
    public Response createBook(Book book) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        // Book must have author.id
        Author author = em.find(Author.class, book.getAuthor().getId());
        if(author == null)
            return Response.status(404).entity("Author not found").build();

        tx.begin();
        book.setAuthor(author);
        em.persist(book);
        tx.commit();
        em.close();

        return Response.ok(book).build();
    }

    @GET
    public Response getAllBooks() {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            List<Book> list = em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
            em.close();
            return Response.ok(list).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500).entity("Database error: " + e.getMessage()).build();
        }
    }

    @GET @Path("/test")
    public Response testEndpoint() {
        return Response.ok("Books endpoint is working!").build();
    }

    @GET @Path("/{id}")
    public Response getOne(@PathParam("id") Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Book b = em.find(Book.class, id);
        em.close();
        return (b == null)
                ? Response.status(404).entity("Book not found").build()
                : Response.ok(b).build();
    }

    @PUT @Path("/{id}")
    public Response update(@PathParam("id") Long id, Book data) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        Book b = em.find(Book.class, id);

        if(b == null) return Response.status(404).build();

        tx.begin();
        b.setTitle(data.getTitle());
        b.setYear(data.getYear());
        b.setIsbn(data.getIsbn());
        if(data.getAuthor()!=null)
            b.setAuthor(data.getAuthor());
        tx.commit();
        em.close();

        return Response.ok(b).build();
    }

    @DELETE @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        Book b = em.find(Book.class, id);

        if(b == null) return Response.status(404).build();

        tx.begin();
        em.remove(b);
        tx.commit();
        em.close();

        return Response.noContent().build();
    }
}

