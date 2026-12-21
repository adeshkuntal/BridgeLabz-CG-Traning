import java.util.*;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        String view = "No";
        String edit = "No";
        String delete = "No";

        if (code < 0) {
            System.out.println("Invalid code");
            return;
        }

        if ((code & 1) != 0) {
            view = "Yes";
        }

        if ((code & 2) != 0) {
            edit = "Yes";
        }

        if ((code & 4) != 0) {
            delete = "Yes";
        }

        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s", code, view, edit, delete);
    }
}

