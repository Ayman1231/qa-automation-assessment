package services;

import io.restassured.response.Response;
import models.Book;

import static io.restassured.RestAssured.given;

public class BooksService {

    private static final String PATH = "/api/v1/Books";

    public Response getAll() {
        return given()
                .when()
                .get(PATH);
    }

    public Response getById(int id) {
        return given()
                .pathParam("id", id)
                .when()
                .get(PATH + "/{id}");
    }

    public Response create(Book book) {
        return given()
                .contentType("application/json")
                .body(book)
                .when()
                .post(PATH);
    }

    public Response update(int id, Book book) {
        return given()
                .contentType("application/json")
                .pathParam("id", id)
                .body(book)
                .when()
                .put(PATH + "/{id}");
    }

    public Response delete(int id) {
        return given()
                .pathParam("id", id)
                .when()
                .delete(PATH + "/{id}");
    }
}
