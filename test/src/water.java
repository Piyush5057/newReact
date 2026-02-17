import java.util.Scanner;

public class water {
    public static void main(String ar[]){
Scanner s=new Scanner(System.in);

System.out.println("Enter the string");
String s1=s.nextLine();

if(s1.matches("[01]+"))
System.out.println("Radix: binary");

else if(s1.matches("[0-7]*"))
System.out.println("Radix:octal");

else if(s1.matches("[A-F][ 0-9]*"))
System.out.println("Radix:Hexadecimal");

else if(s1.matches("[0-9]*"))
System.out.println("Radix:Decimal");

else
System.out.println("Invalid num");
    }

}
