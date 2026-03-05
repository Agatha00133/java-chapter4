//4.15 a
import java.util.Scanner; 
public class age{
public static void main (String[] args){
Scanner input = new Scanner(System.in);
System.out.println("Enter your age");
int age = input.nextInt();
if (age >= 65) {
    System.out.println("Age is greater than or equal to 65");
} else {
    System.out.println("Age is less than 65");
}
}
}

