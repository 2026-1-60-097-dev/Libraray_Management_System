
package library_management_system;


public class Teacher_member extends Member {
    
    public Teacher_member(int id, String name){
        super(id,name);
    }
    

    @Override
    public int getBorrowLimit(){
    return 6;
}
    
    @Override
    public double getFineperDay(){
    return 2;
}
    
}