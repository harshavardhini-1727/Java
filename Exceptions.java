// import java.util.*;
// public class Exception {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int marks = sc.nextInt();
//         if(marks < 35)
//         {
//             throw new ArithmeticException("Fail not eligible for the next level");
//         }
//         else{
//             System.out.println("pass eligible for next level");
//         }
//     }
// }

// import java.util.*;
// public class Exceptions {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         try {
//             int[] arr = new int[10];
//             System.out.println(arr[7]);
//         } catch (Exception e) {
//             System.out.println(e.getMessage());
//         }finally{
//             System.out.println("This is final statement");
//         }
//     }
// }

// import java.util.*;
// public class Exceptions {
//     public static void main(String[] args) {
//         try (Scanner sc = new Scanner(System.in)) {
//             try {
//                 int n = sc.nextInt();
//                 int a = sc.nextInt();
//                 int result = add(n,a);
//                 System.out.println(result);
//             } catch (ArithmeticException e) {
//                 System.out.println(e.getMessage());
//             }
//         }
//     }
//     public static int add(int n, int a)throws ArithmeticException{
//         return n/a;
//     }
// }

// import java.io.*;
// public class Exceptions{
//     public static void main(String[] args) {
//         File file = new File("C:\\Users\\harsh\\Downloads\\Java\\FileException\\fileio.txt");
//         try {
//             if(file.createNewFile()){
//                 System.out.println("File is created");
//             }else{
//                 System.out.println("File is already Existed");
//             }
//         } catch (IOException e) {
//             System.out.println("Error occured in file created");
//         }
//     }
// }

import java.io.FileWriter;
import java.io.IOException;
public class Exceptions{
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("C:\\Users\\harsh\\Downloads\\Java\\FileException\\fileio.txt");
            fw.write("Hello this is my first file handling program\n");
            fw.write("Based on java");
            fw.close();
            System.out.println("Content Written Successfully");
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
