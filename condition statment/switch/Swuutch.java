// import java.util.*;

// public class Swuutch {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter Number:");
//         int a = sc.nextInt();
//         sc.nextLine(); // consume newline

//         System.out.println("Enter action:");
//         String operator = sc.nextLine();

//         System.out.println("Enter Number:");
//         int b = sc.nextInt();

//         int result = 0;

//         switch (operator) {
//             case "+":
//                 result = a + b;
//                 break;

//             case "-":
//                 result = a - b;
//                 break;

//             case "*":
//                 result = a * b;
//                 break;

//             case "%":
//                 result = a % b;
//                 break;

//             default:
//                 System.out.println("Please enter a valid operator.");
//                 sc.close();
//                 return;
//         }

//         System.out.println("Result = " + result);

//         sc.close();
//     }
// }
// array example 
public class Swuutch {
    public static void main(String[] args) {
        int[] Number = {1, 2, 3, 4, 5};

        for (int i = 0; i < Number.length; i++) {
            if (Number[i] == 1) {
                Number[i] = 5;
            }

            System.out.println("i = " + i + ", Number[i] = " + Number[i]);
        }
    }
}