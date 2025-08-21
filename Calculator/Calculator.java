//Here is a calculator designed by me Abel
//it is capable of adding , substracting , multiplication and dividing
package Calculator;

import java.util.Scanner;

public class Calculator{
    public static void main(String[] args){
        //Scanner for users data input
        Scanner input = new Scanner(System.in);

         //enter your first number ...   
         System.out.println("enter your first nmuber...");
         double number_1 = input.nextDouble();  

         //enter the type of operator as it is from the list..
         System.out.println("choose type of operator for your calculation...(+,-,/,*)");
         char operation = input.next().charAt(0);

         //enter your second number ...
         System.out.println("enter your second number...");
         double number_2 = input.nextDouble(); 
        

     
       //validation operator to use
        double answer;
        switch(operation){
            case '+':
                answer = number_1 + number_2 ;
                System.out.println(answer);
                break;

             case '-':
                answer = number_1 - number_2 ;
                System.out.println(answer);
                break;

             case '*':
                answer = number_1 * number_2 ;
                System.out.println(answer);    
                break;

             case '/':
                answer = number_1 / number_2 ;
                if(answer!=0)
                System.out.println("cannot perform this kind of operation");
                else
                System.out.println(answer);
                break;

            default:
                System.out.println("invalid type of operator for users");
        }

        
        input.close();
    }
}