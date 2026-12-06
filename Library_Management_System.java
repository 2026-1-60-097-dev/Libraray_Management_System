package library_management_system;

import java.io.IOException;

public class Library_Management_System {

    public static void main(String[] args) {
        
           Library library = new Library();
        File_Manager fileManager = new File_Manager();
        Input_helper input = new Input_helper();
        
     try{
         fileManager.loadBooks(library);
         fileManager.loadMembers(library);
         fileManager.loadLoans(library);
     }  
     
     catch(FileFormatException e){
         System.out.println("File Error " +e.getMessage() );
     }
     
      catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
     
      for (int choice = -1; choice != 0; ) {

            System.out.println();
            System.out.println("1. Add book");
            System.out.println("2. Add member");
            System.out.println("3. Borrow book");
            System.out.println("4. Return book");
            System.out.println("5. Show books");
            System.out.println("0. Save and exit");

            choice = input.readInt("Choose: ");

                if (choice == 1) {
                int id = input.readInt("Book id: ");
                String title = input.readText("Title: ");
                String author = input.readText("Author: ");
                library.addBook(new Book(id, title, author, true));
            }
            else if (choice == 2) {
                int id = input.readInt("Member id: ");
                String name = input.readText("Name: ");
                int type = input.readInt("1 = Student, 2 = Teacher: ");

                if (type == 1) {
                    library.addMember(new Student_member(id, name));
                }
                else {
                    library.addMember(new Teacher_member(id, name));
                }
            }
            else if (choice == 3) {
                int bookId = input.readInt("Book id: ");
                int memberId = input.readInt("Member id: ");

                try {
                    library.borrowBook(bookId, memberId);
                }
                catch (BookNotAvailableException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                catch (LimitReachedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            else if (choice == 4) {
                int bookId = input.readInt("Book id: ");
                int days = input.readInt("Days kept: ");

                double fine = library.returnBook(bookId, days);
                System.out.println("Fine: " + fine + " taka");
            }
            else if (choice == 5) {
                for (int i = 0; i < library.getBooks().size(); i++) {
                    Book b = library.getBooks().get(i);
                    System.out.println(b.getId() + "  " + b.getTitle() + "  " + b.isIsAvailable());
                }
                   }
     }
    try {
            fileManager.saveAll(library);
        }
        catch (IOException e) {
            System.out.println("Could not save file: " + e.getMessage());
        }
    }
         
   
    
    
    
    
    
    
    
    
    }
