import java.util.Scanner;

public class GasMileage{

public static void main(String[] args){

Scanner input = new Scanner(System.in);
int miles;
double allMiles = 0;
double allGallon = 0;
int gallon;

System.out.println("Enter miles drven or Enter -1 to stop");
miles = input.nextInt();

while(miles != -1){
System.out.println("Enter gallon or Enter -1 to stop" );
gallon = input.nextInt();

double eachTrip = (double)miles / gallon;
System.out.println(eachTrip);

 allMiles += miles;
 allGallon += gallon;

double totalTrip = allMiles/ allGallon;
System.out.println(totalTrip);

System.out.println("Enter miles or Enter -1 to stop");
miles =input.nextInt();
}


}

}
