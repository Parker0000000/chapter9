import java.util.Scanner;

public class testRectangle {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Scanner input = new Scanner(System.in);
        double height;
        double width;
        double newheight;
        double newwidth;
        
        newwidth = input.nextDouble();
        newheight = input.nextDouble();
        Rectangle rectange = new Rectangle(newwidth, newheight);
        System.out.println(rectange.height);

        System.out.println(rectange.getPerimiter()); 
    }
        

        
    
}
