package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseApiTest;
import io.restassured.response.Response;
import models.Book;
import services.BooksService;

public class BooksApiTest extends BaseApiTest {

    private final BooksService booksService = new BooksService();

    @Test
    public void getAllBooksReturnsNonEmptyList() {
        Response response = booksService.getAll();

        Assert.assertEquals(response.statusCode(), 200);

        List<?> books = response.jsonPath().getList("$");
        Assert.assertFalse(books.isEmpty(), "Books list should not be empty");
    }

    @Test
    public void createBookReturnsCorrectPayload() {
        Book payload = new Book(0, "New Book", "A new created book",
                430, "New", "2026-01-01T00:00:00Z");

        Response response = booksService.create(payload);

        Assert.assertEquals(response.statusCode(), 200);

        Book created = response.as(Book.class);
        Assert.assertEquals(created.getTitle(), payload.getTitle());
        Assert.assertEquals(created.getPageCount(), payload.getPageCount());

        // Note: FakeRESTApi does not persist data — the returned body is validated, not a subsequent GET
    }

    @Test
    public void getBookByNonExistentIdReturns404() {
        Response response = booksService.getById(99999);

        Assert.assertEquals(response.statusCode(), 404,
                "Expected 404 for a book ID that does not exist");
    }
}
