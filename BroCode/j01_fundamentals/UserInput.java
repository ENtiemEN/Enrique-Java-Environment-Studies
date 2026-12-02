package BroCode.j01_fundamentals;

/*
variable -> a reusable cotainer for a value. A variable behaves as if it was the value it contains.

Primitive -> simple value stored directly in memory (stack)
Reference -> memory address (stack) that points to the (heap)

Primitives vs Reference
int           string
double        array
char          object
boolean

---
2 step to creating a variable

1. declaration
2. assignment
*/

import java.util.Scanner;

public class UserInput{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        char answer = ' ';
        boolean validInput = false;

        while(!validInput){
            System.out.print("Are you a student? (Y/N) ");
            String input = scanner.nextLine().trim();

            if(input.length() == 1){
                char candidate = Character.toUpperCase(input.charAt(0));

                if(candidate == 'Y' || candidate == 'N'){
                    answer = candidate;
                    validInput = true;
                }else{
                    System.out.println("Invalid input. Enter Y or N");
                }
            }else{
                System.out.println("Invalid input. Please enter only one character (Y/N)");
            }
        }


        switch(answer){
            case 'Y':
                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Age: ");
                int age = scanner.nextInt();

                System.out.print("GPA: ");
                double gpa = scanner.nextDouble();

                System.out.println("Hi " + name + ", " + age + " years old");
                System.out.println("GPA -> " + gpa);
                break;

            case 'N':
                System.out.println("You're not a Student");
                break;

            default:
                System.out.println("Unexpected option");
                break;
        }

        System.out.println("\n --- --- COMMOM ISSUES --- ---\n");
        
        // when u type a number e.g. 23 --(hit enter)--> 23\n
        // if we use after a `.nextline` will catch that '\n'
        System.out.print("Enter your age: ");
        int age1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Favorite Color: ");
        String color = scanner.nextLine();

        System.out.println("Age: " + age1);
        System.out.println("Color: " + color);

        scanner.close();
    }
}