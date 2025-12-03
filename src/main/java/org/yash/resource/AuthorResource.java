package org.yash.resource;



import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.persistence.*;

import org.yash.entity.Author;
import org.yash.entity.Book;
import org.yash.util.JPAUtil;

import java.util.List;

@Path("/authors")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthorResource {

    @POST
    public Author createAuthor(Author author) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(author);
        tx.commit();
        em.close();
        return author;
    }

    @GET
    public List<Author> getAllAuthors() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Author> list = em.createQuery("SELECT a FROM Author a", Author.class).getResultList();
        em.close();
        return list;
    }

    @GET @Path("/{id}")
    public Response getAuthor(@PathParam("id") Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Author a = em.find(Author.class, id);
        em.close();
        return (a == null)
                ? Response.status(404).entity("Author not found").build()
                : Response.ok(a).build();
    }

    @PUT @Path("/{id}")
    public Response updateAuthor(@PathParam("id") Long id, Author updated) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        Author author = em.find(Author.class, id);
        if(author == null) return Response.status(404).build();

        tx.begin();
        author.setName(updated.getName());
        author.setNationality(updated.getNationality());
        tx.commit();
        em.close();
        return Response.ok(author).build();
    }

    @DELETE @Path("/{id}")
    public Response deleteAuthor(@PathParam("id") Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        Author a = em.find(Author.class, id);

        if(a == null) return Response.status(404).build();

        tx.begin();
        em.remove(a);
        tx.commit();
        em.close();
        return Response.noContent().build();
    }

    // 🔥 Get all books by author
    @GET @Path("/{id}/books")
    public List<Book> getBooksByAuthor(@PathParam("id") Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Book> list = em.createQuery(
                        "SELECT b FROM Book b WHERE b.author.id = :id", Book.class)
                .setParameter("id", id)
                .getResultList();
        em.close();
        return list;
    }
}

