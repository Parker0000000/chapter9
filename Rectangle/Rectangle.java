public class Rectangle {
    double width;
        double height;
        double newheight;
        double newwidth;
        
        Rectangle()  {
            width = newwidth;
            height = newheight;
            
            
        }

        Rectangle(double newwidth, double newheight){
            width = newwidth;
            height = newheight;
        }
        
        double getArea() {
            return width * height;
        }

        double getPerimiter() {
            return width + width + height + height;
        }
            
        void setHeight(double newheight) {
            width = newwidth;
            height = newheight;
        }
}
