package com.akbyk.i2iacademyspringboot3.web.exception;

public class BookIdMismatchException extends RuntimeException {

    public BookIdMismatchException() {
        super("Book id in path does not match the id in the request body");
    }
}