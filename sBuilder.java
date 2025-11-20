import java.util.*;
class learnBuilder{
    void operations(){
        StringBuilder sb= new StringBuilder("Hello");
        System.out.println(sb);
        System.out.println(sb.charAt(0));
        sb.setCharAt(0,'C');
        System.out.println(sb);
        sb.insert(5, 'w');
        System.out.println(sb);
        sb.delete(5,sb.length());
        System.out.println(sb); 
        sb.append('W');
        sb.append('o');
        sb.append('r');
        sb.append('l');
        sb.append('d');
        sb.delete(0, 1);
        sb.insert(0, 'H');
        System.out.println(sb);
    }

    void reverse(){
       StringBuilder sb=new StringBuilder("Hello");
       for(int i=0;i<sb.length()/2;i++){
        int front=i;
        int back=sb.length()-1-i;
        char frontChar=sb.charAt(front);
        char backChar=sb.charAt(back);
        sb.setCharAt(front, backChar);
        sb.setCharAt(back, frontChar);
       }
       System.out.println(sb);
    }

}

public class sBuilder {
    public static void main(String[] args){
        learnBuilder l= new learnBuilder();
        l.operations();
        l.reverse();
    }
    
}
