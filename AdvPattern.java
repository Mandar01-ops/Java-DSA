import java.util.*;
class patterns{
    void butterfly(int a){
           for(int i=1; i<=a;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            int spaces=2*(a-i);
            for(int j=1;j<=spaces;j++){
               System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
           }

           for(int i=a; i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            int spaces=2*(a-i);
            for(int j=1;j<=spaces;j++){
               System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
           }
    }

    void Rhombus(int a){
          for(int i=1;i<=a;i++){
            for(int j=a-i;j>=1;j--){
                System.out.print(" ");
            }
            for(int j=1;j<=a;j++){
                System.out.print("* ");
            }
            System.out.println();
          }
    }

    void numPymd(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }

    void palindromePymd(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    void diamond(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

public class AdvPattern {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        patterns p=new patterns();
        p.butterfly(n);
        p.Rhombus(n);
        p.numPymd(n);
        p.palindromePymd(n);
        p.diamond(n);
    }
}

