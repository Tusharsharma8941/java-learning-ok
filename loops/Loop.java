// for loop start
// Agar koyi bhi letter 100time print karna ho yah usse jada to isse ka use kar skta h
// public class Loop{
//     public static void main(String[] args){
//         for(int counter = 0; counter <100; counter = counter + 1)
//         {
//             System.out.println("Hello World");
//         }
//     }
// } 
// Q1 print the for 0 to 10
// public class Loop{
//   public static void main(String[] args){
//         // counter++ => counter= counter+1
//          for(int counter = 0; counter <11; counter++)
//          {
//              System.out.println(counter+" ");
//          }
//      }
//  } 
// for loop end
// white loop start
//  public class loop{
//     public static void main( String[] args){
//         int i = 0;
//         while(i <11){
//             System.out.println(i);
//             i = i + i; //i++;
//         }
//     }
// do while  condition
//  public class loop{
//     public static void main( String[] args){
//         int i = 0;
//         do{ 
//             System.out.println(i);
//             i = i + i; //i++;
//         } while(i < 11);
//     }
//  }
//  Q2 print the sum of first n natural numbers 
//   n=4
import java.util.*;
 public class Loop{
    public static void main( String args []){
        Scanner sc = new Scanner (System.in);
        int n= sc.nextInt();
         
         int sum = 0;
         for(int i=0; i<=n; i++){
            sum = sum + i;
         }
         System.out.println(sum);
        }
    }