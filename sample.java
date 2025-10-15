
// public class sample{
//     public static void main(String[] args) {
//         int a=10;
//         int b=20;
//         System.out.println("the sum of a and b is "+ (a+b));
//     }
// }
import java.util.*;
// public class sample{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter first number ");
//         int a = sc.nextInt();
//         System.out.println("enter second number ");
//         int b = sc.nextInt();
//         System.out.println("the sum of a and b is "+(a+b));
//     }
// }

// public class sample{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         double num = sc.nextInt();
//         int adjust;
//         adjust = (int)num;
//         System.out.println(adjust);
//     }
// }

// public class sample{
//     public static void main(String[] args) {
//         int sum = 0;
//         // int count=1;
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter the number");
//         int n = sc.nextInt();
//         while(0 < n){
//             sum+=n;
//             n--;
//         }
//          System.out.print(sum);
//     }
// }

// public class sample{
//     public static void main(String[] args) {
//         int n=10899;
//         while(n>0){
//             int lastdig = n%10;
//             System.out.print(lastdig);
//             n = n/10;
//         }
//     }
// }

// public class sample {
//     public static void main(String[] args) {
//         int rev = 0;
//         int n = 10899;
//         while (n > 0) {
//             int lastdig = n % 10;
//             rev=(rev*10)+lastdig;
//             n=n/10;
//         }
//         System.out.print(rev);
//     }
// }
// public class sample {
//     public static int factorial(int n) {
//         int fact = 1;
//         for (int i = 1; i <= n; i++) {
//             fact = fact * i;
//         }
//         return fact;
//     }

//     public static void main(String[] args) {
//         System.out.print(factorial(5));
//     }
// }

// public class sample{
//     public static int fact(int n){
//         int facto = 1;
//         for(int i=1;i<=n;i++){
//             facto*=i;
//         }
//         return facto;
//     }

//     public static int binn(int n , int r){
//         int fact_n = fact(n);
//         int fact_r = fact(r);
//         int fact_n_r = fact(n-r);
//         int finale=fact_n/(fact_r*fact_n_r);
//         return finale;
//     }

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a :");
//         int a = sc.nextInt();
//         System.out.println("enter b :");
//         int b = sc.nextInt();
//         System.out.print(binn(a,b));
//     }
// }

public class sample {
    // public static boolean isprime(int n) {
    // if (n == 2) {
    // return true;
    // }
    // for (int i = 2; i <= n - 1; i++) {
    // if (n % i == 0) {
    // return false;
    // }
    // }
    // return true;
    // }

    // public static int collectprime(int m) {
    // for (int i = 2; i <= m; i++) {
    // if (isprime(i)) {
    // System.out.println("primes is :" + i);
    // }
    // }
    // return 0;
    // }

    // public static void main(String[] args) {
    // int set=collectprime(15);
    // System.out.print(set);
    // }/

    // public static int buystocks(int stocks[]) {
    // int minbuy = Integer.MAX_VALUE;
    // int maxprofit = 0;
    // for (int i = 0; i < stocks.length; i++) {
    // if (minbuy < stocks[i]) {
    // int profit = (stocks[i] - minbuy);
    // maxprofit = Math.max(maxprofit,profit);
    // } else {
    // minbuy = stocks[i];
    // }
    // }
    // return maxprofit;
    // }

    // public static void main(String[] args) {
    // int stocks[] = { 7, 1, 3, 5, 6, 4,9 };
    // System.out.print(buystocks(stocks));
    // }

    // public static int trappedwater(int height[]) {
    // int n = height.length;

    // // left max
    // int leftmax[] = new int[n];
    // leftmax[0] = height[0];
    // for (int i = 1; i < height.length; i++) {
    // leftmax[i] = Math.max(height[i], leftmax[i-1]);
    // }

    // // right max

    // int rightmax[] = new int[n];
    // rightmax[n - 1] = height[n - 1];
    // for (int i = n - 2; i >= 0; i--) {
    // rightmax[i] = Math.max(height[i], rightmax[i+1]);
    // }

    // int totaltrappedwater = 0;

    // for (int i = 0; i < height.length; i++) {
    // int waterlevel = Math.min(leftmax[i], rightmax[i]);
    // totaltrappedwater += (waterlevel - height[i]);
    // }
    // return totaltrappedwater;

    // }

    // public static void main(String[] args) {
    // int height[] = { 5, 8, 2, 0, 3, 9, 6, 1 };
    // System.out.print(trappedwater(height));
    // }

    // public static void printspiral(int spiral[][]) {
    // int startrow = 0;
    // int startcol = 0;
    // int endcol = spiral.length - 1;
    // int endrow = spiral.length - 1;

    // while (startrow <= endrow && startcol <= endcol) {

    // // top
    // for (int i = startcol; i <= endcol; i++) {
    // System.out.print(spiral[startrow][i] + " ");
    // }

    // // right
    // for (int i = startrow + 1; i <= endrow; i++) {
    // System.out.print(spiral[i][endcol] + " ");
    // }

    // // bottom
    // for (int i = endcol - 1; i >= startcol; i--) {
    // if (startrow == endrow) {
    // break;
    // }
    // System.out.print(spiral[endrow][i] + " ");
    // }

    // // left
    // for (int i = endrow - 1; i >= startrow + 1; i--) {
    // if (startcol == endcol) {
    // break;
    // }
    // System.out.print(spiral[i][startcol] + " ");
    // }
    // startrow++;
    // startcol++;
    // endrow--;
    // endcol--;
    // }
    // }

    // public static void main(String[] args) {
    // int spiral[][] = {
    // { 1, 8, 0, 6 },
    // { 0, 6, 1, 8 },
    // { 9, 4, 3, 2 },
    // { 3, 5, 7, 1 }
    // };

    // printspiral(spiral);
    // }

    // public static int checkarr(int arr1[], int arr2[]) {
    // for (int i = 0; i < arr1.length; i++) {
    // for (int j = 0; j < arr2.length; j++) {
    // if (arr1[i] == arr2[j]) {
    // return 1;
    // }
    // }
    // }
    // return 0;
    // }

    // public static void main(String[] args) {
    // int arr1[] = { 2, 4, 6, 8, 5 };
    // int arr2[] = { 4, 0, 8,9, 5, 8 };
    // System.out.print(checkarr(arr1, arr2));
    // }

    // public static boolean checkarr(int arr1[], int arr2[]) {
    // if (arr1.length != arr2.length) {
    // return false;
    // }

    // Arrays.sort(arr1);
    // Arrays.sort(arr2);

    // for (int i = 0; i < arr1.length; i++) {
    // if (arr1[i] != arr2[i]) {
    // return false;
    // }
    // }
    // return true;
    // }

    // public static void main(String[] args) {
    // int arr1[] = { 2, 4, 6, 8, 5 };
    // int arr2[] = { 4, 2, 8, 6, 5, };
    // System.out.print(checkarr(arr1, arr2));
    // }

    // public static void mergearr(int arr1[], int arr2[]) {
    // int totallenght = arr1.length + arr2.length;
    // int newarr[] = new int[totallenght];
    // for (int i = 0; i < totallenght; i++) {
    // for (int j = 0; j < totallenght; j++) {
    // newarr[i] = arr1[i];
    // newarr[j] = arr2[j];
    // }
    // }

    // Arrays.sort(newarr);
    // for (int i = 0; i < newarr.length; i++) {
    // System.out.print(newarr[i] + " ");
    // }
    // }

    // public static void main(String[] args) {
    // int arr1[] = { 2, 4, 6, 8, 5 };
    // int arr2[] = { 4, 2, 8, 6, 5, };
    // mergearr(arr1, arr2);
    // }

    // public static int[] mergedarr(int arr1[], int arr2[]) {
    // int newarr[] = new int[arr1.length + arr2.length];
    // int k = 0;
    // int j = 0;
    // int i = 0;
    // while (i < arr1.length && j < arr2.length) {
    // if (arr1[i] <= arr2[j]) {
    // newarr[k++] = arr1[i++];
    // } else {
    // newarr[k++] = arr2[j++];
    // }
    // }
    // if (i < arr1.length) {
    // newarr[k++] = arr1[i++];
    // }
    // if (j < arr2.length) {
    // newarr[k++] = arr2[j++];
    // }
    // Arrays.sort(newarr);
    // return newarr;
    // }

    // public static void main(String[] args) {
    // int arr1[] = { 2, 4, 6, 8 };
    // int arr2[] = { 1, 3, 5, 7 };
    // int result[] =mergedarr(arr1, arr2);
    // for(int i=0;i<result.length;i++){
    // System.out.print(result[i]+" ");
    // }
    // }

    // public static boolean str(String s) {
    // int j = s.length() - 1;
    // for (int i = 0; i < s.length(); i++) {
    // if (s.charAt(i) != s.charAt(j--)) {
    // return false;
    // }
    // }
    // return true;
    // }

    // public static void main(String[] args) {
    // String s = "markram";
    // System.out.println(str(s));
    // }

    // public static boolean optimizedstr(String s) {
    // int end = s.length()-1;
    // int i = 0;
    // for (i = 0; i < s.length() / 2; i++) {
    // if (s.charAt(i) != s.charAt(end)) {
    // return false;
    // }
    // end--;
    // }
    // return true;
    // }

    // public static void main(String[] args) {
    // String s = "racecar";
    // System.out.println(optimizedstr(s));
    // }

    // public static String revstr(String str) {
    // String newstr = " ";
    // for (int i = str.length() - 1; i >= 0; i--) {
    // newstr += str.charAt(i);
    // }
    // return newstr;
    // }

    // public static void main(String[] args) {
    // String str = "maruti";
    // System.out.print(revstr(str));
    // }

    // public static int maxarr(int height[]) {
    // int max = Integer.MIN_VALUE;
    // for (int i = 0; i < height.length; i++) {
    // if (max < height[i]) {
    // max = height[i];
    // }
    // }
    // return max;
    // }

    // public static void main(String[] args) {
    // int height[] = { 2, 5, 9, 3, 1, 7 };
    // System.out.print(maxarr(height));
    // }

    // public static void dia_sum(int matrix[][]) {
    // int prime_sum=0;
    // int sec_sum=0;
    // for (int i = 0; i < matrix.length; i++) {
    // for (int j = 0; j < matrix.length; j++) {
    // if (i == j) {
    // prime_sum+=matrix[i][j];
    // }
    // if (i + j == matrix.length - 1) {
    // sec_sum +=matrix[i][j];
    // }
    // }
    // }
    // System.out.println("prime sum is "+prime_sum);
    // System.out.println("sec sum is "+sec_sum);
    // }

    // public static void main(String[] args) {
    // int matrix[][] = {
    // { 8, 2, 5, 6 },
    // { 5, 2, 1, 7 },
    // { 7, 0, 3, 6 },
    // { 8, 9, 2, 4 }
    // };
    // dia_sum(matrix);
    // }

    // public static int majority(int matrix[]) {
    // int count = 0;
    // for (int i = 0; i < matrix.length; i++) {
    // int newval = matrix[i];
    // for (int j = 0; j < matrix.length; j++) {
    // if (matrix[j] == newval) {
    // count++;
    // }
    // }
    // if (count > matrix.length / 2) {
    // // System.out.println("the value occures in an array :" + count+" " +
    // "times");
    // return newval;
    // }
    // }
    // return -1;
    // }

    // public static void main(String[] args) {
    // int matrix[] = { 2, 8, 6, 0, 7, 4, 3, 2, 7, 8, 7, 2, 5,7, 4 };
    // System.out.print(majority(matrix));
    // }

    // public static void checkbrackets(String exp1) {
    // int end = exp1.length() - 1;
    // int count = 0;
    // for (int i = 0; i < exp1.length(); i++) {
    // if (exp1.charAt(i) != exp1.charAt(end)) {
    // count++;
    // }
    // end--;
    // }
    // if (count >= exp1.length()) {
    // System.out.println("true");
    // } else {
    // System.out.println("false");
    // }

    // }

    // public static void main(String[] args) {
    // String exp1 = "{]()]}";
    // checkbrackets(exp1);
    // }

    // public static void movezero(int matrix[]) {
    // int count = 0;
    // for (int i = 0; i < matrix.length; i++) {
    // if (matrix[i] != 0) {
    // matrix[count] = matrix[i];
    // count++;
    // }
    // }
    // while (count < matrix.length) {
    // matrix[count] = 0;
    // count++;
    // }
    // for (int i = 0; i < matrix.length; i++) {
    // System.out.print(matrix[i] + " ");
    // }
    // }

    // public static void main(String[] args) {
    // int matrix[] = { 2, 8, 0, 4, 6, 0, 7, 1, 0, 6 };
    // movezero(matrix);
    // }

    // public static int majority(int matrix[]) {
    //     int count = 0;
    //     int max = Integer.MIN_VALUE;
    //     for (int i = 0; i < matrix.length; i++) {
    //         int curr = matrix[i];
    //         for (int j = 0; j < matrix.length; j++) {
    //             if (curr == matrix[j]) {
    //                 count++;
    //             }
    //         }
    //         if (max < count) {
    //             max = curr;
    //         }
    //     }
    //     return max;
    // }

    // public static void main(String[] args) {
    //     int matrix[] = { 2, 4, 7, 1, 8, 2, 6, 5, 4, 4, 1 };
    //     System.out.print(majority(matrix));
    // }
}
