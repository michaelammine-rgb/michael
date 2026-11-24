package com.student.librarymanagementsysytem;
import java.util.ArrayList;
public class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }
    public Library(ArrayList<Book> books){
        this.books=books;
    }
    public void addBoook(Book book){
        for(Book b: books){
            if(b.getIsbn().equalsIgnoreCase(book.getIsbn())){
                System.out.println("Book already exists!");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully!");
    }
    public void viewAllBooks(){
        if(books.isEmpty()){
            System.out.println("No books available.");
            return;
        }
        for(Book book: books){
            book.displayBookDetails();
            System.out.println("----------------");
        }
    }
    public void searchByTitle(String title){
        boolean found=false;
        for(Book book : books){
            if(book.getTitle().equalsIgnoreCase(title)){
            book.displayBookDetails();
            found=true;
        }
    }
        if(!found){
            System.out.println("Book not found!");
        }
    }
    public void searchByISBN(String isbn){
        for(Book book : books){
            if(book.getIsbn().equalsIgnoreCase(isbn)){
                book.displayBookDetails();
                return;
            }
        }}
      
        public void borrowBook(String isbn){
            for(Book book : books){
                if(book.getIsbn().equalsIgnoreCase(isbn)){
                    if(book.getAvailableCopies() > 0){
                        book.setAvailableCopies(book.getAvailableCopies() -1);
                        System.out.println("Bppk borrowed successfully!");
                    }
                    else{
                        System.out.println("No copies available");
                    }
                    return;
                }
            }
        }
        public void returnBook(String isbn){
            for(Book book : books){
               if(book.getIsbn().equalsIgnoreCase(isbn)){
                    if(book.getAvailableCopies()<book.getTotalCopies()){
                        book.setAvailableCopies(book.getAvailableCopies() + 1);
                        System.out.println("Book returned successfully!");
                    }else{
                        System.out.println("All copies are available!");
                    }  
                    return;
                    }
               } 
            
            }
        public ArrayList<Book>getBooks(){
            return books;
        }
        public void deleteBook(String isbn, boolean confirm) {
    if (!confirm) {
        System.out.println("Deletion cancelled!");
        return;
    }

    for (int i = 0; i < books.size(); i++) {
        if (books.get(i).getIsbn().equalsIgnoreCase(isbn)) {
            books.remove(i);
            System.out.println("Book deleted successfully!");
            return;
        }
    }

        }}
    
