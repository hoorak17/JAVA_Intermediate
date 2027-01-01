package lang.object.equals;

public class EqualsMainV1 {
    static void main() {
        UserV1 user1 = new UserV1("id-100");
        UserV1 user2 = new UserV1("id-100");

        System.out.println("identity =" + (user1 == user2));
        System.out.println("equality =" + (user1.equals(user2)));//기본 equals는 ==과 동일하 기능을함.


    }
}
