package course;
import java.util.Scanner;
class calculator{
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("choose an operator: +, _,*,/");
    char operator =input.next().charAt(0);
    System.out.println("Enter first number:");
    Double number1 = input.nextDouble();
   System.out.println("Enter second number:");
    Double number2 = input.nextDouble();
    Double result;
     switch (operator) {
        case '+':
        result = number1+number2;
        System.out.println("Result:"+result);
            
            break;
        case '_':
        result = number1+number2;
        System.out.println("Result:"+result);
          break;
        case '*':
        result = number1*number2;
        System.out.println("Result:"+result);
            break;
        case '/':
        if(number2!=0){
            result =number1/number2;
            System.out.println("Result:"+result);

        }
        else{
            System.out.println("error: division by zero is not allowed");
        }
        break;
        default:
        System.out.println("invalid operator");
            break;
    }
        input.close();



     
    
  }  
}

