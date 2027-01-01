package lang.object.equals;

import java.util.Objects;

public class UserV2 {

    private String id;

    public UserV2(String id) {
        this.id = id;
    }
    /*@Override
    public boolean equals(Object obj) {
        UserV2 user = (UserV2) obj;
        boolean result = id.equals(user.id);
        return result;
    }*/
    //정확한 equals 구현은 이산수학에서 배운 그거 만족해야됨


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserV2 userV2 = (UserV2) o;
        return Objects.equals(id, userV2.id);
    }//Alt Ins 누르면 알아서 잘 해줌.
}
