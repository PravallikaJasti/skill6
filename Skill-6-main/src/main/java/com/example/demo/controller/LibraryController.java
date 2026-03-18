package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.demo.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    //1 welcome
    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Online Library";
    }

    //2 count
    @GetMapping("/count")
    public int count(){
        return 100;
    }

    //3 price
    @GetMapping("/price")
    public double price(){
        return 499.99;
    }

    //4 books
    @GetMapping("/books")
    public List<String> books(){
        return Arrays.asList("Java","Spring Boot","Python","Data Structures");
    }

    //5 books by id
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id){
        return "Details of book id: "+id;
    }

    //6 search using request param
    @GetMapping("/search")
    public String search(@RequestParam String title){
        return "Searching for book: "+title;
    }

    //7 author path variable
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name){
        return "Books written by "+name;
    }

    //8 add book POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book){
        bookList.add(book);
        return "Book Added Successfully";
    }

    //9 view books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks(){
        return bookList;
    }
}