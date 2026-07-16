import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while(true){
        System.out.print("Bitte geben Sie eine Zahl ein:");
        int zahl = input.nextInt();
        if (zahl % 5 == 0)
        {
            if (zahl % 3 == 0)
                System.out.println("FizzBuzz");
            else
                System.out.println("Fizz");
        }
        else if (zahl % 3 == 0)
            System.out.println("Buzz");
        else
            System.out.println(zahl);

        }
    }
}