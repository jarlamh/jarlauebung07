package h1;                              

public class Zahl {                      
                                         
    public boolean even;                 
    public boolean small;                
    public boolean positive;             
    public int num;                      
                                         
    public Zahl() { }                    
                                         
    public Zahl(int num) {               
        this.num = num;                  
                                         
        setEven();                       
        setPositive();                   
        setSmall();                      
    }                                    
                                         
    public void setEven() {              
        this.even = (this.num % 2 == 0); 
    }                                    
                                         
    public void setPositive() {          
        this.positive = (this.num > 0);  
    }                                    
                                         
    public void setSmall() {             
        this.small = (this.num < 100);   
    }                                    
}                                        
                                         
                                         