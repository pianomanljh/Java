import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Homework9 {
    public static void main(String[] args) {
        String getId, getPassword;
        Map<String, String> id = new HashMap<String, String>();
        try {
            BufferedReader f = new BufferedReader(new FileReader("db.txt"));
            String line;
            String[] data;
            while ((line = f.readLine()) != null) {
                data = line.split(" ");
                id.put(data[0], data[1]);
            }
            f.close();
        } catch (FileNotFoundException e) {
            System.out.println("db.txt 파일을 찾을 수 없습니다.");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("i/o error\n");
            e.printStackTrace();
        }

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
