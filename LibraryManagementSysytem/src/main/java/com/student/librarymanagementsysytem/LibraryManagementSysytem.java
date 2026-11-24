package com.student.librarymanagementsysytem;
import java.util.ArrayList; 
import java.util.Scanner;
public class LibraryManagementSysytem {


    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
    ArrayList<Book> savedBooks=FileManager.loadBooks();
    Library library=new Library(savedBooks);
    int choice=0;
    while(choice !=7){
        System.out.println("==================");
        System.out.println("1. Add book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Borrow Book");
        System.out.println("5. Return Book");
        System.out.println("6. Delete Book");
        System.out.println("7. Exit");
        System.out.println("====================");
        System.out.println("Enter your choice");
        try {
            choice=Integer.parseInt(input.nextLine());
            switch(choice){
                case 1:
                    System.out.println("Enter book title");
                    String title=input.nextLine();
                    System.out.println("Enter author");
                    String author =input.nextLine();
                    System.out.println("Enter ISBN");
                    String isbn=input.nextLine();
                    System.out.println("Enter category");
                    String category=input.nextLine();
                    System.out.println("Enter total copies:");
                    int totalCopies =Integer.parseInt(input.nextLine());
                    Book book=new Book(title,author,isbn,category,totalCopies);
                    library.addBoook(book);
                    
                    break;
                case 2:
                   library.viewAllBooks();
                   break;
                case 3:
                    System.out.println("1. Search by Title");
                    System.out.println("2. Search by ISBn");
                    System.out.println("Enter your choice:");
                    
                    int searchChoice= Integer.parseInt(input.nextLine());
                    if(searchChoice==1){
                        System.out.println("Enter book title");
                        String searchTitle=input.nextLine();
                        library.searchByTitle(searchTitle);
                    }
                    else if (searchChoice ==2){
                        System.out.println("Enter ISBN");
                        String searchISBN=input.nextLine();
                        library.searchByISBN(searchISBN);
                    }else{
                        System.out.println("Invalid search choice!");
                    }
                    break;
                case 4:
                    System.out.println("Enter ISBN of the books to borrow");
                    String borrowISBN=input.nextLine();
                    library.borrowBook(borrowISBN);
                    break;
                case 5:
                    System.out.println("Enter ISBN of the book to return:");
                    String returnISBN=input.nextLine();
                    library.returnBook(returnISBN);
                    break;
                case 6:
                    System.out.println("Enter ISBN of the book to delete:");
                    String deleteISBN=input.nextLine();
                    System.out.println("Are you sure you want to delete this book?(y/n)");
                    String confirm = input.nextLine();
                    if(confirm.equalsIgnoreCase("y")){
                        
                    
                     library.deleteBook(deleteISBN,true);
                    }else{
                        library.deleteBook(deleteISBN, false);
                    }
                    break;
                case 7:
                    FileManager.saveBooks(library.getBooks());
                    System.out.println("Thank you  for using the Library Management System!");
                    break;
                default:
                    System.out.println("Invalid choice ! Try again.");
            }
        }catch(NumberFormatException e){
            System.out.println("Please enter a valid number!");
        }
    }
    input.close();
    }
    
}
