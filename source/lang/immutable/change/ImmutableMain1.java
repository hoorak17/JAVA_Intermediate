package lang.immutable.change;

public class ImmutableMain1 {

    static void main() {
        ImmutableObj obj1 = new ImmutableObj(10);
        ImmutableObj obj2 = obj1.add(20);

        System.out.println("obj1 = " + obj1.getValue());
        System.out.println("obj2 = " + obj2.getValue());

        //기존 객체의 값은 그대로 두고 새로 하나더 만들어서 반환을 해버림으로 문제 해결함.


    }
}
