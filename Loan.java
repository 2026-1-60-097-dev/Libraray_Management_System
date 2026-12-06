
package library_management_system;



public class Loan {
    
    private Book book;
    private Member member;
    private int dayskept;

    public Loan(Book book, Member member, int dayskept) {
        this.book = book;
        this.member = member;
        this.dayskept = dayskept;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public int getDayskept() {
        return dayskept;
    }

    public void setDayskept(int dayskept) {
        this.dayskept = dayskept;
    }
    
}
