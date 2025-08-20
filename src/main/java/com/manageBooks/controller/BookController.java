package com.manageBooks.controller;

import com.manageBooks.entity.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    private List<Book> books=new ArrayList<>();
    BookController(){
        books.add(new Book(1l,"AsGoodBoy","Shubham"));
        books.add(new Book(2l,"MyFirstBook" ,"Satyam"));
    }
    @GetMapping
   public List<Book> getAllBooks(){
        return books;
   }
   @GetMapping("/{id}")
    public Book getById(@PathVariable Long id){
        return  books.stream().filter(bo ->bo.getId().equals(id)).findFirst().orElse(null);
   }
   @PostMapping
   public Book createBook(@RequestBody Book book){
       book.setId((long) (books.size() + 1));
       books.add(book);
       return book;
   }

   @PutMapping("/{id}")
   public  Book updateBook(@PathVariable Long id,@RequestBody Book book){
        Book existingBook=books.stream().filter(book1 -> book1.getId().equals(id)).findFirst().orElse(null
        );
        if(existingBook!=null){
            existingBook.setTitle(book.getTitle());
            existingBook.setAuthor(book.getAuthor());
            return existingBook;
        }
        return null;
   }
   @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id){
        books.removeIf(book -> book.getId().equals(id));

   }

}
