package h3;                                              
                                                         
public class Mensch {                                    
                                                         
    public String name;                                  
    public int gebJahr;                                  
    public int alter;                                    
                                                         
    public Mensch() { }                                  
                                                         
    public Mensch(String name, int gebJahr) {            
        this.name = name;                                
        this.gebJahr = gebJahr;                          
                                                         
        setAlter();                                      
    }                                                    
                                                         
    public void setName(String name) {                   
        this.name = name;                                
    }                                                    
                                                         
    public void setGebJahr(int gebJahr) {                
        this.gebJahr = gebJahr;                          
    }                                                    
                                                         
    public void setAlter() {                             
        final int aktuellesJahr = 2025;                  
        this.alter = aktuellesJahr - this.gebJahr;       
        if (this.alter < 0) {                            
            this.alter = 0;                              
        }                                                
    }                                                    
                                                         
    public String getName() {                            
        return this.name;                                
    }                                                    
                                                         
    public int getGebJahr() {                            
        return this.gebJahr;                             
    }                                                    
                                                         
    public int getAlter() {                              
        return this.alter;                               
    }                                                    
}                                                        
                                                         
                                                         
