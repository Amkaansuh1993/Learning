package Learning.HackerRank.Java.Introduction;

import java.util.Scanner;

public class JavaEndoffile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ln = 0;
        while ( sc.hasNext() ) {
            System.out.println(++ln+" "+sc.nextLine());
        }
        sc.close();
    }
}
