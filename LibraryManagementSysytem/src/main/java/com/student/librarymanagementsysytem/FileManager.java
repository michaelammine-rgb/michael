/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.student.librarymanagementsysytem;
import java.io.*;
import java.util.ArrayList;
public class FileManager {
    private static final String FILE_NAME ="books.txt";
    public static void saveBooks(ArrayList<Book>books){
        try(PrintWriter writer=new PrintWriter(new FileWriter(FILE_NAME))){
            for(Book book : books){
                writer.println(
                book.getTitle() +"," +
                        book.getAuthor() + "," +
                        book.getIsbn()+","+
                        book.getCategory()+","+
                        book.getTotalCopies() + "" +
                        book.getAvailableCopies());
            }
            System.out.println("Books saves Successfuly");
        }catch(IOException e){
                System.out.println("Error saving books: "+ e.getMessage());
                }
    }
    public static ArrayList<Book> loadBooks(){
        ArrayList<Book> books= new ArrayList<>();
        File file=new File(FILE_NAME);
        if(!file.exists()){
            return books;
        }
        try(BufferedReader reader= new BufferedReader(new FileReader(file))){
            String line;
            while((line=reader.readLine())!=null){
                String[]data=line.split(",",-1);
                if(data.length == 6){
                    Book book =new Book(data[0],
                            data[1],
                            data[2],
                            data[3], Integer.parseInt(data[4])
                    );
                    books.add(book);
                }
            }
            System.out.println("Books loaded successfully!");
            
        } catch(IOException e){
            System.out.println("Error loading books: "+ e.getMessage());
        }
        return books;
    }
}
