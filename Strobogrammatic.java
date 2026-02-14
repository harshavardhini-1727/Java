// import java.util.*;
// public class Strobogrammatic {
//     // public static void main(String[] args) {
//     //     Scanner sc = new Scanner(System.in);
//     //     int num = sc.nextInt();
//     //     find(num);
//     //     System.out.println(num);
//     // }
//     static boolean find(int num)
//     {
//         int temp = num;
//         int rev = 0;
//         int rem = 0;
//        while(num != 0){
//             temp = num % 10;
//             int flag = 0;
//             if(rem == 1 || rem == 0 || rem == 8){
//                 flag = rem;
//             }
//             else if(rem == 6){
//                 flag = 9;
//             }
//             else if(rem == 9){
//                 flag = rem;
//             }
//             else{
//                 return false;
//             }
//             rev = rev * 10 + flag;
//             num = num / 10;

//             if(temp == rev){
//                 return false;
//             }
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         find(num);
//         System.out.println(num);
//     }
// }
