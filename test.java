import java.util.*;
class test{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int rev=0;
        int temp=num;
        while(temp!=0){
            int lastDigit=temp%10;
            rev=rev*10+lastDigit;
            temp=temp/10;
        }
        if(rev==num){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
        sc.close();
    }
}