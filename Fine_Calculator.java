
package library_management_system;

public class Fine_Calculator {
    
    public double calculate(Loan loan ){
        
        int free_Days = 14;
        int late_Days= loan.getDayskept()-free_Days;
        
        if (late_Days<=0){
            return 0;
        }
        return late_Days*loan.getMember().getFineperDay();
    }
    
}
