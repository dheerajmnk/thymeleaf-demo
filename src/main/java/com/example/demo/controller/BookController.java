package com.example.demo.controller;

import com.example.demo.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BookController {

    @GetMapping("/books")
    public String books(Model model) {
        List<Book> books = List.of(
                new Book("Head First Java", "Kathy Sierra", true),
                new Book("Designing Data-Intensive Applications", "Martin Kleppmann", false),
                new Book("Clean Code", "Robert C. Martin", true)
        );

        model.addAttribute("books", books);

        return "books";
    }
}
