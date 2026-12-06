
package library_management_system;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class File_Manager {
    
    public void saveBooks(Library library) throws IOException {

        try (FileWriter out = new FileWriter("books.txt")) {

            ArrayList<Book> books = library.getBooks();

            for (int i = 0; i < books.size(); i++) {

                Book b = books.get(i);

                out.write(b.getId() + "," + b.getTitle() + "," + b.getAuthor() + "," + b.isIsAvailable() + "\n");
            }
        }
             }

       public void saveMembers(Library library) throws IOException {

        try (FileWriter out = new FileWriter("members.txt")) {

            ArrayList<Member> members = library.getMembers();

            for (int i = 0; i < members.size(); i++) {

                Member m = members.get(i);
                String type = "TEACHER";

                if (m instanceof Student_member) {
                    type = "STUDENT";
                }

                out.write(type + "," + m.getId() + "," + m.getName() + "\n");
            }
        }
       }
     public void saveLoans(Library library) throws IOException {

        try (FileWriter out = new FileWriter("loans.txt")) {

            ArrayList<Loan> loans = library.getLoans();

            for (int i = 0; i < loans.size(); i++) {

                Loan l = loans.get(i);

                out.write(l.getBook().getId() + "," + l.getMember().getId() + "," + l.getDayskept() + "\n");
            }
        }
    }
    public void saveAll(Library library) throws IOException {

        saveBooks(library);
        saveMembers(library);
        saveLoans(library);
}
      public void loadBooks(Library library) throws IOException, FileFormatException {

        try (BufferedReader reader = new BufferedReader(new FileReader("books.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 4) {
                    throw new FileFormatException("Wrong line in books.txt: " + line);
                }

                try {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String author = parts[2];
                    boolean available = Boolean.parseBoolean(parts[3]);

                    Book book = new Book(id, title, author, available);

                    library.addBook(book);

                } catch (NumberFormatException e) {
                    throw new FileFormatException("Bad number in books.txt: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("books.txt not found. Starting with no books.");
        }
    }
 public void loadMembers(Library library) throws IOException, FileFormatException {

        try (BufferedReader reader = new BufferedReader(new FileReader("members.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");
                if (parts.length != 3) {
                    throw new FileFormatException("Wrong line in members.txt: " + line);
                }

     try {
      String type = parts[0];
      
     int id = Integer.parseInt(parts[1]);
      String name = parts[2];

        if (type.equals("STUDENT")) {
                        library.addMember(new Student_member(id, name));

     } else if (type.equals("TEACHER")) {
             library.addMember(new Teacher_member(id, name));
                    } else {
                        throw new FileFormatException("Unknown member type: " + line);
                    }

                } catch (NumberFormatException e) {
                    throw new FileFormatException("Bad number in members.txt: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("members.txt not found. Starting with no members.");
        }
    }
     public void loadLoans(Library library) throws IOException, FileFormatException {

        try (BufferedReader reader = new BufferedReader(new FileReader("loans.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

            
            if (parts.length != 3) {
           throw new FileFormatException("Wrong line in loans.txt: " + line);
                }

                try {
                    int bookId = Integer.parseInt(parts[0]);
                    int memberId = Integer.parseInt(parts[1]);
                    int days = Integer.parseInt(parts[2]);

                    // id diye book ar member khuje ber kori
                    Book book = library.findBook(bookId);
                    Member member = library.findMember(memberId);

                    if (book == null || member == null) {
                        
                        throw new FileFormatException("Loan has unknown book or member: " + line);
                    }

                    Loan loan = new Loan(book, member, days);

                    library.getLoans().add(loan);

       } catch (NumberFormatException e) {
           
                    throw new FileFormatException("Bad number in loans.txt: " + line);
                }
              }

        } catch (FileNotFoundException e) {
            System.out.println("loans.txt not found. Starting with no loans.");
        }
    }
    public void loadAll(Library library) throws IOException, FileFormatException {

        loadBooks(library);
        loadMembers(library);
        loadLoans(library);
    }
}
    
    
