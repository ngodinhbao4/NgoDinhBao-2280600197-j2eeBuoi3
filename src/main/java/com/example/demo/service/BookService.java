package com.example.demo.service;

import com.example.demo.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private int nextId = 3;

    public BookService() {
        books.add(new Book(1, "j2ee", "tác giả A")); //
        books.add(new Book(2, "Phát triển ứng dụng", "tác giả B")); //
    }

    public List<Book> getAllBooks() {
        return books; //
    }

    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    public boolean updateBook(int id, Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                // Chỉ cập nhật Title và Author, giữ nguyên ID cũ
                Book existingBook = books.get(i);
                existingBook.setTitle(updatedBook.getTitle());
                existingBook.setAuthor(updatedBook.getAuthor());
                return true;
            }
        }
        return false;
    }

    public boolean deleteBook(int id) {
        boolean removed = books.removeIf(b -> b.getId() == id); //
        if (removed) {
            reIndexBooks(); // Gọi hàm xếp lại ID
        }
        return removed;
    }

    // Hàm sắp xếp lại ID để không bị khoảng trống
    private void reIndexBooks() {
        for (int i = 0; i < books.size(); i++) {
            books.get(i).setId(i + 1); // Gán ID bắt đầu từ 1
        }
        nextId = books.size() + 1; // Cập nhật ID tiếp theo sẽ bằng độ dài danh sách + 1
    }

    public Optional<Book> getBookById(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst(); //
    }
}