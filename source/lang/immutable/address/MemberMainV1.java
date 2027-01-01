package lang.immutable.address;

public class MemberMainV1 {

    static void main() {
        Address address = new Address("서울");

        MemberV1 memberA = new MemberV1("회원A", address);
        MemberV1 memberB = new MemberV1("회원B", address);

        System.out.println("memberA = " + memberA);
        System.out.println("memberB = " + memberB);

        memberB.getAddress().setValue("부산");
        System.out.println();
        System.out.println("memberA = " + memberA);
        System.out.println("memberB = " + memberB);

    }
}
