package Learning.HackerRank.Java.Strings;

import java.util.Arrays;
import java.util.Scanner;

public class JavaSubstringComparisons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int k = sc.nextInt();
        String[] str_arr = new String[str.length()-k+1];
        for ( int i = 0; i <= str.length()-k; i++ )
        {
            str_arr[i]=str.substring(i, i+k);
        }
        Arrays.sort(str_arr);   
        System.out.println(str_arr[0]+"\n"+str_arr[str_arr.length-1]);
    }
}
