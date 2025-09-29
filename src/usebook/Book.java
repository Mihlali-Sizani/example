
package usebook;


public abstract class Book {
    private String title;
    private double price;
    
    
    public Book(String title){
        this.title = title;
    }
    
     public String getTitle(){
        return title;
        
    }
      public double getPrice(){
        return price;
    }
       protected void setPrice(double price){
        this.price = price;
    }
    public abstract void setPrice();
    
    @Override
    public String toString(){
        return getTitle() + " costs R" + getPrice ();
    }
}
