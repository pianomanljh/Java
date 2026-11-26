import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Homework8 {
    public static void main(String[] args) {
        String getId, getPassword;
        Map<String, String> id = new HashMap<String, String>();
        id.put("myId", "myPass");
        id.put("myId2", "myPass2");
        id.put("myId3", "myPass3");

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("id와 password를 입력해주세요.");
            System.out.print("id : ");
            getId = sc.nextLine().trim();
            if (id.containsKey(getId)) {
                System.out.print("password : ");
                getPassword = sc.nextLine().trim();
                if (getPassword.equals(id.get(getId))) {
                    System.out.println("id와 비밀번호가 일치합니다.");
                    break;
                }
                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.\n");
                continue;
            }
            System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.\n");
        }
    }
}
