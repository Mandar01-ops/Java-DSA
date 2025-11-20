import java.util.*;

class learn2DArrays{
    void DefineArray(int arr[][],Scanner sc, int rows, int columns){
       for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            arr[i][j]=sc.nextInt();
        }
       }

       for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            System.out.print(arr[i][j]);
        }
        System.out.println();
       }
    }

    void FindElement(int arr[][],int rows,int coloumns, Scanner sc){
        System.out.println("Enter the number you want to find:");
        int num=sc.nextInt();
        for(int i=0;i<rows;i++){
            for(int j=0;j<coloumns;j++){
                if(num==arr[i][j]){
                    System.out.println("The number is present at position:"+i+","+j);
                }
            }
        }
    }

}

public class twoDArrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        learn2DArrays l=new learn2DArrays();
        int row=sc.nextInt();
        int column=sc.nextInt();
        int arr[][]=new int[row][column];
        l.DefineArray(arr,sc,row,column);
        l.FindElement(arr, row, column, sc);
    }
   
}
