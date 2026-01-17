import java.util.Scanner;

        public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Простой калькулятор");
        System.out.println("Введите первое число");
        double num1 = sc.nextDouble();

        System.out.println("Введите оператора(+,-,*,/):");
        String Operator = sc.next();
         System.out.println("Введите второе число:");
         double num2 = sc.nextDouble();

         double result;

         switch (Operator) {
             case "+":
                 result = num1 + num2;
                 break;
             case "-":
                 result = num1 - num2;
                 break;
             case "*":
                 result = num1 * num2;
                 break;
             case "/":
                 if (num2 == 0) {
                     System.out.println("Ошибка: деление на 0!");
                     return;
                 }
                 result = num1 / num2;
                 break;
             default:
                 System.out.println("Ошибка:неизвестный оператор!");
                 return;
         }
         System.out.println("Рузультат:"+result);
         }
    }
