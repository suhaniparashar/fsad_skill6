package klu.SpringBoot_Skill_6;

import java.util.ArrayList;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Library {

    private List<BookList> bookList = new ArrayList<>();
   
    @PostMapping("/addbook")
    public String addBook(@RequestBody BookList book) {
        bookList.add(book);
        return "Book added successfully: " + book.getTitle();
    }
    
    
    @GetMapping("/viewbooks")
    public List<BookList> viewBooks() {
        return bookList;
    }
}