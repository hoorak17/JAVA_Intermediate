package lang.object.poly;

public class ObjPolyEx1 {

    static void main() {
        Dog dog = new Dog();
        Car car =  new Car();

        action(dog);
        action(car);

    }

    private static void action(Object obj) {

        //다운캐스팅 기억이 잘 안나네
        if(obj instanceof Dog dog){
            dog.sound();
        } else if(obj instanceof Car car){
            car.move();
        }

    }
}
