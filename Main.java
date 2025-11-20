import java.util.*;
class Baseclass {
    private int num1=10;
    public int num2=20;
    protected int num3=30;
    int num4=30;
    public void display(){
        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num3);
        System.out.println(num4);
    }
}

public class Main{
    public static void main(String[] args) {
    Baseclass obj=new Baseclass();
    obj.display();
    System.out.println(obj.num1); //It won't work because it is private member
    }
}