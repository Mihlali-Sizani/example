
package usebook;


public class ScienceBook extends Book{
    
    public ScienceBook(String title){
        super(title);
        setPrice();
    }
    @Override
    public void setPrice(){
        setPrice(49.99);
    }
    
}
