import java.util.*;
public class ifelse {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        int a=sc.nextInt();
        if(age>=18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Not Adult");
        }
        if (a%2==0) {
            System.out.println("The number is even");
        }
        else{
            System.out.println("Number is odd");
        }
     }
}
