
package usebook;


public class Fiction extends Book {
    
    public Fiction(String title){
        super(title);
        setPrice();
    }
    @Override
    public void setPrice(){
        setPrice(24.99);
    }
    
}
