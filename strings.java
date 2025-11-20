import java.util.*;

class learnStr{
       void StrOps(Scanner sc){
           String firstName=sc.nextLine();
           String lastName=sc.nextLine();
           String fullName=firstName+" "+lastName;//concatination
           System.out.println(fullName);
           System.out.println(fullName.length());//length of a string

           for(int i=0;i<fullName.length();i++){
            System.out.println(fullName.charAt(i));
           }
       }

       void Comparestring(){
        String string1="Mandar";
        String string2="Mandar";
        if(string1.compareTo(string2)==0){
            System.out.println("Strings are equal");
        }
        else{
            System.out.println("Strings are not equal");
        }
       }

       void subString(){
        String sentence="My name is mandar";
        String name= sentence.substring(11);
        System.out.println(name);
       }
}

public class strings {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        learnStr s= new learnStr();
        s.StrOps(sc);
        s.Comparestring();
        s.subString();
    }
    
}
