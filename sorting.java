import java.util.*;
class learnSort{
    void printarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
           }
    }

       void bubbleSort(int arr[]){
           for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
           }
           printarray(arr);
       }

       void selectionSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int smallest=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[smallest]>arr[j]){
                    smallest=j;
                }
            }
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }
        System.out.println();
        printarray(arr);
       }

       void insertionSort(int arr[]){
        for(int i=0;i<arr.length;i++){
            int current=arr[i];
            int j=i-1;
            while(j>=0 && current<arr[j]){
                arr[j+1]=arr[j];
                j--;
            }
        }
        System.out.println();
        printarray(arr);
       }
}


public class sorting {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        learnSort l=new learnSort();
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        l.bubbleSort(arr);
        l.selectionSort(arr);
        l.insertionSort(arr);
    }
}
