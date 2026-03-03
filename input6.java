import java.util.*;
public class input6{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        // next line only capture string without space
        // String input =sc.next();
        // System.out.println(input);


        String fullname = sc.nextLine();
        System.out.println(fullname);

        int number = sc.nextInt();
        System.out.print(number);

        float deci = sc.nextFloat();
        System.out.print(deci);

    }
}