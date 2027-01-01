package lang.object.test;

import java.awt.*;

public class RectangleMain {
    static void main() {
        Rectangle rec1 = new Rectangle(100,20);
        Rectangle rec2 = new Rectangle(100,20);
        System.out.println(rec1);
        System.out.println(rec2);
        System.out.println(rec1 == rec2);
        System.out.println(rec1.equals(rec2));




    }
}
