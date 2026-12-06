
package library_management_system;

import java.util.ArrayList;
public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();
    private Fine_Calculator Fine_Calculator = new Fine_Calculator();

    public ArrayList<Book> getBooks() {
        return books;
    }
    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }
    public ArrayList<Member> getMembers() {
        return members;
    }
    public void setMembers(ArrayList<Member> members) {
        this.members = members;
    }
    public ArrayList<Loan> getLoans() {
        return loans;
    }    public void setLoans(ArrayList<Loan> loans) {
        this.loans = loans;
    }
    public Fine_Calculator getFine_Calculator() {
        return Fine_Calculator;
    }
    public void setFine_Calculator(Fine_Calculator Fine_Calculator) {
        this.Fine_Calculator = Fine_Calculator;
    }
     public void addBook(Book book) {
        books.add(book); 
    }
      public void addMember(Member member) {
           members.add(member);
    }
       public Book findBook(int id) {  
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                return books.get(i);
        }
        }
        return null;
           }
        public Member findMember(int id) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == id) {
                return members.get(i);
         }
             }
        return null;
      }
          public int countLoans(Member member) {
        int count = 0;
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getMember() == member) {
                count++;
         }
             }
        return count;
    }
public void borrowBook(Book book, Member member)
            throws BookNotAvailableException, LimitReachedException {
    
        if (book.isIsAvailable() == false) {
            
            throw new BookNotAvailableException("This book is already borrowed");
        }
        if (countLoans(member) >= member.getBorrowLimit()) {
            throw new LimitReachedException("Borrow limit reached");
        }
        book.setIsAvailable(false);
        Loan loan = new Loan(book, member, 0);
        loans.add(loan);
    }
 public void borrowBook(int bookId, int memberId)
            throws BookNotAvailableException, LimitReachedException {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book != null && member != null) {
            borrowBook(book, member);
        } else {
            System.out.println("Book or member not found");
        }
    }
  public double returnBook(int bookId, int daysKept) {
      
        for (int i = 0; i < loans.size(); i++) {
            Loan loan = loans.get(i);
            if (loan.getBook().getId() == bookId) {
                loan.setDayskept(daysKept);
                loan.getBook().setIsAvailable(true);
                double fine = Fine_Calculator.calculate(loan);
                loans.remove(i);
                return fine;
            }
        }
        System.out.println("This book is not borrowed");
        return 0;
    }
}
