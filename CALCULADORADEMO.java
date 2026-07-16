import java.util.Scanner;

public class CALCULADORADEMO {

   /*
        This basic calculator was created to practice basic concepts of coding
        such as; functions, loops, multiple option menus, input validations, etc., feel free to use it anytime.
    */

    public static double addition (double a, double b) {return a+b;}

    public static double subtraction (double a, double b) {return a-b;}

    public static double multiplication (double a, double b) {return a*b;}

    public static double division (double a, double b){return a/b;}

    public static double getValidNumber(Scanner scanner){
        while (true){
            try {
                return Double.parseDouble(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("ERROR: you can only insert numbers, please try again");
            }
        }
    }


    public static void main(String[] args) {
        var Consola = new Scanner(System.in);

        int userOption;
        boolean exit=false;

        while (!exit){
            System.out.print("""
                    ***** BASIC CALCULATOR SYSTEM *****
                    
                    Choose the operation you want to do from the menu below
                    1- Addition
                    2- Subtraction
                    3- Multiplication
                    4- Division
                    5- Exit.
                    
                    Input your choice:\s""");
            userOption=(int) getValidNumber(Consola);

            switch (userOption){
                case 1:{
                    System.out.print("First number for the addition: ");
                    double numA =getValidNumber(Consola);
                    System.out.print("Second number for the addition: ");
                    double numB =getValidNumber(Consola);
                    System.out.println("Result of adding "+ numA + " and "+numB+ " is "+ addition(numA,numB) );
                    break;
                }
                case 2:{
                    System.out.print("First number for the subtration: ");
                    double numA =getValidNumber(Consola);
                    System.out.print("Second number for the subtration: ");
                    double numB =getValidNumber(Consola);
                    System.out.println("Result of subtracting "+ numA + " and "+numB+ " is "+ subtraction(numA,numB));
                    break;
                }
                case 3:{
                    System.out.print("First number for the multiplication: ");
                    double numA =getValidNumber(Consola);
                    System.out.print("Second number for the multiplication: ");
                    double numB =getValidNumber(Consola);
                    System.out.println("Result of multipliying "+ numA + " and "+numB+ " is "+ multiplication(numA,numB));
                    break;
                }
                case 4:{
                    System.out.println("First number for the division (the dividend): ");
                    double numA=getValidNumber(Consola);
                    System.out.println("Second number for the division (the divisor)");
                    double numB=getValidNumber(Consola);

                    if(numB!=0){
                        System.out.println("The result of dividing "+ numA+ " by "+ numB+ " is "+ division(numA,numB));
                    }else {
                        System.out.println("ERROR: You cannont divide by zero");
                    }
                    break;
                }
                case 5:{
                    System.out.println(" Exiting the system..... thank you for using my work");
                    exit=true;
                    break;
                }
                default:{
                    System.out.println("ERROR .-  You´ve entered an invalid option, please try again, cheking the menu options");
                }
            }
        }



    }
}
