/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library_management_system;

/**
 *
 * @author DELL
 */
public class Student_member extends Member{
    
    public Student_member(int id, String name){
        super(id,name);
    }
    
    @Override
    public int getBorrowLimit(){
        
        return 3;
    }
    
    @Override
    public double getFineperDay(){
        return 5;
        
    }
}
