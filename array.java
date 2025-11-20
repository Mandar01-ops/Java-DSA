import java.util.*;
class learnArray{
    void iniArray(int arr[], Scanner sc){
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }

    void searchElement(int arr[],int x){
        int num=x;
       for(int i=0;i<arr.length;i++){
          if(num==arr[i]){
            System.out.println("Number found at index:"+i);
          }
       }
    }
}

public class array {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        learnArray a=new learnArray();
        int size=sc.nextInt();
        int arr[]=new int[size];
        a.iniArray(arr,sc);
        int x=sc.nextInt();
        a.searchElement(arr,x);
    }
}
