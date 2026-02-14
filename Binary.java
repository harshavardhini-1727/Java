// import java.util.*;
// public class Binary {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i =0; i< n;i++)
//         {
//             arr[i] = sc.nextInt();
//         }
//         int key = sc.nextInt();
//         int result = BinarySearch(arr,key,n-1,0);
//         System.out.println(result);

//     }
//     public static int BinarySearch(int arr[], int key,int r,int l)
//     {
//         int mid = (l + r) / 2;
//         while(l <= r)
//         {
//             if(arr[mid] < key)
//             {
//                 return key;
//             }
//             else if(arr[mid] < key)
//             {
//                 l = mid + 1;
//             }
//             else if(arr[mid] > key)
//             {
//                 r = mid - 1;
//             }
//         }
//         return -1;
//     }
// }
