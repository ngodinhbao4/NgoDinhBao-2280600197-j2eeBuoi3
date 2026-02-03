package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    @GetMapping("/home")
    public String index() {
        return "index";
    }

    // Hiển thị danh sách
    @GetMapping("/books-ui")
    public String showBooks(Model model) {
        model.addAttribute("listBooks", bookService.getAllBooks());
        return "book-list";
    }

    // Trang thêm sách mới
    @GetMapping("/books-ui/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book()); // Tạo đối tượng rỗng cho form
        return "add-book";
    }

    // Xử lý lưu sách mới
    @PostMapping("/books-ui/save")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookService.addBook(book);
        return "redirect:/books-ui";
    }

    // Trang chỉnh sửa sách
    @GetMapping("/books-ui/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id).orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        model.addAttribute("book", book);
        return "edit-book";
    }

    // Xử lý cập nhật
    @PostMapping("/books-ui/update/{id}")
    public String updateBook(@PathVariable int id, @ModelAttribute("book") Book book) {
        bookService.updateBook(id, book);
        return "redirect:/books-ui";
    }

    // Xử lý xóa
    @GetMapping("/books-ui/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books-ui";
    }
}