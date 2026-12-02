package pruebaarraylist;
import java.util.ArrayList;

public class PruebaArrayList {

    public static void main(String[] args) {
        ArrayList<String> personalities = new ArrayList<String>();
        personalities.add("Ada Love");
        personalities.add("Alan T");
        personalities.add("Grace H");
        
        String name = personalities.get(1);
        System.out.println(name);
        System.out.println("The size of the Array List is: " + personalities.size());
        personalities.remove(0);
        personalities.set(1,  "Margaret Ham");
        System.out.println(personalities);
        
        
        
    }
    
    
    
    
    
    
    
 
    
}
