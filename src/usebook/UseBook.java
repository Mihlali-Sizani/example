
package usebook;

public class UseBook {

    
    public static void main(String[] args) {
        
        Fiction aNovel = new Fiction ("Huckleberry Finn");
        
        NonFiction aManual = new NonFiction("Elements of Style");
        
        ScienceBook aScienceBook = new ScienceBook("A Brief History of Time");
        
        System.out.println("Fiction: " + aNovel);
        System.out.println("Non-Fiction: " + aManual);
        System.out.println("Science: " + aScienceBook);
        
    }
    
}
