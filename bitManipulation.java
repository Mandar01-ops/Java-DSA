import java.util.*;
public class bitManipulation {
    public static void main(String[] args){
        int n=5;//get bit
        int position=2;
        int bitmask=1<<position;
        if((bitmask & n) == 0){
            System.out.println("position was zero");
        }
        else{
            System.out.println("position was one");
        }

        int a=5;//set bit
        int pos=1;
        int bitmask1=1<<pos;
        int newnumber= bitmask1 | a;
        System.out.println(newnumber);

        int m=5;//clear bit
        int pos1=2;
        int bitMask=1<<pos1;
        int temp=~(bitMask);
        int newnumber2=temp & m;
        System.out.println(newnumber2);

        int num=5;//update bit(turn 0 to 1)
        int pos3=1;
        int bitmask2=1<<pos3;
        int temp1=~(bitmask2);
        int newnumber3= temp1 & num;
        System.out.println((newnumber3));

        int num2=5;// update bit (turn 1 to 0)
        int pos4=1;
        int bitmask3=1<<pos4;
        int newnumber4=bitmask3 | num2;
        System.out.println(newnumber4);

    }
} 
