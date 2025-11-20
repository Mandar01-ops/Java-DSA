import java.util.*; 
class patterns{
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    for(int i=1;i<=a;i++){
        for(int j=1;j<=a+1;j++){
            System.out.print("* ");
        }
        System.out.println();
    }

    for(int i=1;i<=a;i++){
        for(int j=1;j<=a+1;j++){
            if(i==1 || j==1 || i==a || j==a+1){
                System.out.print("* ");
            }
            else{
                System.out.print("  ");
            }
        }
        System.out.println();
    }

    for(int i=0;i<a;i++){
        for(int n=0;n<=i;n++){
            System.out.print("* ");
        }
        System.out.println();
    }

    for(int i=0;i<a;i++){
        for(int j=a;j>i;j--){
            System.out.print("* ");
        }
        System.out.println();
    }

    for(int i=0;i<a;i++){
        for(int j=0;j<=a-i;j++){
            System.out.print("  ");
        }
        for(int j=0;j<=i;j++){
            System.out.print("* ");
        }
        System.out.println();
    }

    for(int i=a;i>0;i--){
        for(int j=1;j<=i;j++){
            System.out.print(j);
        }
        System.out.println();
    }

    int number=1;
    for(int i=0;i<a;i++){
        for (int j=0;j<=i;j++){
            System.out.print(number+" ");
            number++;
        }
        System.out.println();
    }

    for(int i=1;i<=a;i++){
        for(int j=1;j<=i;j++){
            if((i+j)%2==0){
                System.out.print("1 ");
            }
            else{
                System.out.print("0 ");
            }
        }
        System.out.println();
    }
 }
}

