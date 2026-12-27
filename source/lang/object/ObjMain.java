package lang.object;

public class ObjMain {

    static void main() {
        Child child = new Child();
        child.parentMethod();
        child.childMethod();


        String string = child.toString();
        System.out.println(string);
    }
}
