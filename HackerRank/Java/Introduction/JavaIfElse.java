package Learning.HackerRank.Java.Introduction;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class JavaIfElse {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try {
            int num = Integer.parseInt(reader.readLine().trim());
            if (num %2 == 1) {
                System.out.println("Weird");
            } else {
                if (num >= 2 && num <= 5) {
                    System.out.println("Not Weird");
                } else if (num >= 6 && num <= 20) {
                    System.out.println("Weird");
                } else if (num > 20) {
                    System.out.println("Not Weird");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
