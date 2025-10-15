import java.io.PrintStream;
import java.util.*;

public class arr {

    // --------------------- linear search

    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("enter the valid marks number");
    // int key = sc.nextInt();
    // int marks[] = { 2, 4, 6, 8, 10, 12, 14 };
    // for (int i = 0; i < marks.length; i++) {
    // if (key == marks[i]) {
    // System.out.print("the index of number is " + i);
    // break;
    // }
    // }
    // System.out.print("entered a wrong number");

    // }

    // ------------------------find maximum in a array

    // public static void findlarg(int marks[], int currmarks) {
    // for (int i = 0; i < marks.length; i++) {
    // if (marks[i] > currmarks) {
    // currmarks = marks[i];
    // }
    // }
    // System.out.print("the largest marks is :" + currmarks);
    // }

    // public static void main(String[] args) {
    // int marks[] = { 50, 80, 60, 33, 87, 56 };
    // int currmarks = 0;
    // findlarg(marks, currmarks);
    // }

    // -----------------------binary search

    // public static void sorTing(int marks[]) {
    // Arrays.sort(marks);
    // for (int i = 0; i < marks.length; i++) {
    // System.out.print(marks[i] + " ");
    // }
    // }

    // public static int bin_search(int marks[], int key) {
    // int mid = marks.length / 2;
    // while (mid > 0) {
    // if (marks[mid] == key) {
    // return mid;
    // } else if (marks[mid] > key) {
    // mid = mid - 1;
    // } else {
    // mid = mid + 1;
    // }
    // }
    // return 0;
    // }

    // public static void main(String[] args) {
    // int marks[] = { 55, 88, 56, 77, 20, 96 };
    // int currindex = Integer.MAX_VALUE;
    // Scanner sc = new Scanner(System.in);
    // int key = sc.nextInt();
    // sorTing(marks);

    // System.out.println();
    // System.out.println("key found at index :"+bin_search(marks, key));

    // }

    // ----------------------------- reverse array

    // public static void revarr(int marks[]) {
    // for (int i = 0; i < marks.length; i++) {
    // for (int j = marks.length - 1; j > i; j--) {
    // int temp = marks[j];
    // marks[j] = marks[i];
    // marks[i] = temp;
    // }
    // }

    // for (int i = 0; i < marks.length; i++) {
    // System.out.print(marks[i] + " ");
    // }
    // }

    // public static void main(String[] args) {
    // int marks[] = { 66, 85, 80, 45, 92 };
    // revarr(marks);
    // }

    // ----------------------------print pair

    // public static void printpair(int numbers[]) {
    // for (int i = 0; i < numbers.length; i++) {
    // int curr = numbers[i];
    // for (int j = i + 1; j < numbers.length; j++) {
    // System.out.print("(" + curr + "," + numbers[j] + ")");
    // }
    // System.out.println();
    // }
    // }

    // public static void main(String[] args) {
    // int numbers[] = { 2, 4, 6, 8, 10 };
    // printpair(numbers);
    // }

    // ---------------------------------print subarrays

    // public static void printsub(int numbers[]) {
    // for (int i = 0; i < numbers.length; i++) {
    // int start = i;
    // for (int j = i; j < numbers.length; j++) {
    // int end = j;
    // for (int k = start; k <= end; k++) {
    // System.out.print(numbers[k] + " ");
    // }
    // System.out.println();
    // }
    // System.out.println();
    // }
    // }

    // public static void main(String[] args) {
    // // array must be sorted
    // int numbers[] = { 2, 4, 6, 8, 10 };
    // printsub(numbers);
    // }

    // ---------------------------trapping rain water

    // public static int trappedwater(int height[]) {
    // // left max
    // int n = height.length;
    // int leftmax[] = new int[n];
    // leftmax[0] = height[0];
    // for (int i = 1; i < n; i++) {
    // leftmax[i] = Math.max(height[i], leftmax[i - 1]);
    // }

    // // right max
    // int rightmax[] = new int[n];
    // rightmax[n - 1] = height[n - 1];
    // for (int i = n - 2; i >= 0; i--) {
    // rightmax[i] = Math.max(height[i], rightmax[i + 1]);
    // }

    // int totaltrapwater = 0;

    // for (int i = 0; i < n; i++) {
    // int waterlevel = Math.min(rightmax[i], leftmax[i]);
    // totaltrapwater += waterlevel - height[i];
    // }
    // return totaltrapwater;
    // }

    // public static void main(String[] args) {
    // int height[] = { 6, 2, 0, 1, 5, 3, 8 };
    // System.out.print("total trapped water is :" + trappedwater(height));
    // }

    // ---------------------------buy and sell stock

    // public static void sellstocks(int stocks[]) {
    // int buystocks = Integer.MAX_VALUE;
    // int maxprofit = 0;
    // for (int i = 0; i < stocks.length; i++) {
    // if (buystocks < stocks[i]) {
    // int profit = stocks[i] - buystocks;
    // maxprofit = Math.max(profit, maxprofit);
    // } else {
    // buystocks = stocks[i];
    // }
    // }
    // if (buystocks < maxprofit) {
    // System.out.print("the maximum profit from the stocks is :" + maxprofit);
    // }
    // if (buystocks > maxprofit) {
    // System.out.print("sorry your money is lost, try again!! ");
    // }
    // }

    // public static void main(String[] args) {
    // int stocks[] = { 11, 8, 6, 4, 2, 1 };
    // sellstocks(stocks);
    // }

    // ------------------------2d array printing

    // public static void main(String[] args) {
    // int matrix[][] = new int[3][3];
    // int n = matrix.length;
    // System.out.println("enter your number one by one");
    // Scanner sc = new Scanner(System.in);
    // for (int i = 0; i < n; i++) {
    // for (int j = 0; j < matrix[0].length; j++) {
    // matrix[i][j] = sc.nextInt();
    // }
    // }

    // for (int i = 0; i < n; i++) {
    // for (int j = 0; j < matrix[0].length; j++) {
    // System.out.print(matrix[i][j] + " ");
    // }
    // System.out.println();
    // }

    // -----------------------------Searching in a 2D array

    // public static void searcharr(int matrix[][],int key){
    // int n=matrix.length;
    // int m=matrix[0].length;
    // for(int i=0;i<n;i++){
    // for(int j=0;j<m;j++){
    // if(matrix[i][j]==key){
    // System.out.print("the keys found at :"+"("+i+","+j+")");
    // }
    // System.out.println();
    // }
    // }
    // }

    // public static void main(String[] args) {
    // int matrix[][]={{2,8,7},{5,8,7},{8,5,3}};
    // int key=8;
    // searcharr(matrix,key);
    // }

    // }

    // ---------------------Spiral Matrix---------------------------------->>>>>>

    // public static void spiralmatrix(int matrix[][]) {
    // int startrow = 0;
    // int endrow = matrix.length - 1;
    // int startcol = 0;
    // int endcol = matrix.length - 1;

    // while (startrow <= endrow && startcol <= endcol) {

    // // top
    // for (int i = startcol; i <= endcol; i++) {
    // System.out.print(matrix[startrow][i] + " ");
    // }

    // // right
    // for (int i = startrow + 1; i <= endrow; i++) {
    // System.out.print(matrix[i][endcol] + " ");
    // }

    // // bottom
    // for (int i = endcol - 1; i >= startcol; i--) {
    // if (startrow == endrow) {
    // break;
    // }
    // System.out.print(matrix[endrow][i] + " ");
    // }

    // // left
    // for (int i = endrow - 1; i >= startrow + 1; i--) {
    // if (startcol == endcol) {
    // break;
    // }
    // System.out.print(matrix[i][startcol] + " ");
    // }
    // startrow++;
    // startcol++;
    // endrow--;
    // endcol--;
    // }
    // System.out.println();
    // }

    // public static void main(String[] args) {
    // int matrix[][] = {
    // { 2, 8, 7, 6 },
    // { 8, 5, 7, 0 },
    // { 7, 2, 1, 5 },
    // { 4, 9, 1, 3 }
    // };
    // spiralmatrix(matrix);
    // }

    // --------------------------------stair type search in 2d array

    // public static void srtairsearch(int matrix[][], int key) {
    // int col = matrix[0].length - 1;
    // int row = 0;
    // while (row < matrix.length && col >= 0) {
    // if (key == matrix[row][col]) {
    // System.out.print("key found at index :" + "(" + row + "," + col + ")");
    // break;
    // } else if (key < matrix[row][col]) {
    // col--;
    // } else {
    // row++;
    // }
    // }

    // }

    // public static void main(String[] args) {
    // int matrix[][] = {
    // { 1, 3, 4, 7 },
    // { 8, 9, 11, 13 },
    // { 15, 17, 19, 21 },
    // { 23, 27, 28, 30 }
    // };
    // int key = 11;
    // srtairsearch(matrix, key);
    // }

    // ------------------------------daigonal sum-----------------------------

    // public static int sumdiagonal(int matrix[][]) {
    // int sum = 0;
    // for (int i = 0; i < matrix.length; i++) {
    // for (int j = 0; j < matrix[0].length; j++) {
    // // primary
    // if (i == j) {
    // sum += matrix[i][j];
    // }

    // else if (i + j == matrix.length - 1) {
    // sum += matrix[i][j];
    // }
    // }
    // }
    // return sum;
    // }

    // public static void main(String[] args) {
    // int matrix[][] = {
    // { 1, 8, 2, 8 },
    // { 8, 2, 6, 4 },
    // { 8, 0, 5, 5 },
    // { 2, 8, 5, 6 }

    // };

    // System.out.print(sumdiagonal(matrix));
    // }

    // -----------------------------max element in an array

    // public static int maxelement(int matrix[]) {
    // int currnum = Integer.MIN_VALUE;
    // for (int i = 0; i < matrix.length; i++) {
    // if (matrix[i] > currnum) {
    // currnum = matrix[i];
    // }
    // }
    // return currnum;
    // }

    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("enter a size of an array");
    // int initialize = sc.nextInt();
    // int matrix[] = new int[initialize];
    // System.out.print("enetr an array as that size :");
    // for (int i = 0; i < initialize; i++) {
    // matrix[i] = sc.nextInt();
    // }

    // System.out.print(maxelement(matrix));
    // }

    // -----------------------------count odd and even in an array

    // public static void countoddeven(int height[]) {
    // int odd = 0;
    // int even = 0;
    // for (int i = 0; i < height.length; i++) {
    // if (height[i] % 2 == 0) {
    // even++;
    // } else {
    // odd++;
    // }
    // }
    // System.out.print("number of oddd number in an array is :" + odd);
    // System.out.println();
    // System.out.println("number of even number in an array is :" + even);
    // }

    // public static void main(String[] args) {
    // int height[] = { 2, 8, 6, 4, 2, 5 };
    // countoddeven(height);
    // }

    // --------------------------reverse a given string

    // public static void reversestring(String height) {
    // String restring = " ";
    // for (int i = height.length()-1; i >= 0; i--) {
    // restring += height.charAt(i);
    // }
    // System.out.println("original string is :" + height);
    // System.out.print("reversed string is :" + restring);
    // }

    // public static void main(String[] args) {
    // String height = "programming";
    // reversestring(height);
    // }

    // -----------------------number is prime

    // public static boolean checkprime(int num) {
    // // int check = num-1;
    // if (num < 2) {
    // return false;
    // }
    // for (int i = 2; i < num; i++) {
    // if (num % i == 0) {
    // return false;
    // }
    // }
    // return true;
    // }

    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("enter your number");
    // int num = sc.nextInt();
    // System.out.print(checkprime(num));
    // }

    // --------------------find second largest

    // public static int secLargest(int matrix[]) {
    // int fristlargest = Integer.MIN_VALUE;
    // int secondlar = Integer.MIN_VALUE;

    // for (int i = 0; i < matrix.length; i++) {
    // if (matrix[i] > fristlargest) {
    // fristlargest = matrix[i];
    // }
    // }

    // for(int i=0;i<matrix.length;i++){
    // if(secondlar < matrix[i] && matrix[i] < fristlargest){
    // secondlar = matrix[i];
    // }
    // }

    // return secondlar;
    // }

    // public static void main(String[] args) {
    // int matrix[] = { 2, 8, 6, 5, 4, 3 };
    // System.out.print(secLargest(matrix));
    // }

    // -------------------------------string palindrome

    // public static boolean checkpalindrome(String check) {
    // int start = 0;
    // int end = check.length() - 1;
    // while (start < end) {
    // if (check.charAt(start) != check.charAt(end)) {
    // return false;
    // }
    // start++;
    // end--;
    // }
    // return true;
    // }

    // public static void main(String[] args) {
    // String check = "markram";
    // System.out.print(checkpalindrome(check));

    // }

    // ----------------------------sum of a number

    // public static void sumnum(int num) {
    // int totalsum = 0;
    // // int n = num;
    // while (num > 0) {
    // int lastdigit = num % 10;
    // totalsum += lastdigit;
    // num = num / 10;
    // }
    // System.out.print(totalsum);
    // }

    // public static void main(String[] args) {
    // int num = 786;
    // sumnum(num);
    // }

    // --------------------------------factorial program

    // public static int fact(int n) {
    // int facto = 1;
    // for (int i = 1; i <= n; i++) {
    // facto = facto * i;
    // }
    // return facto;
    // }

    // public static void main(String[] args) {
    // int n = 6;
    // System.out.print(fact(n));
    // }

    // --------------------------------merged two sorted array

    // public static int[] mergetwodarr(int arr1[], int arr2[]) {
    // int totallenght = arr1.length + arr2.length;
    // int finalarr[] = new int[totallenght];
    // int i = 0; // for arr1
    // int j = 0; // for arr2
    // int k = 0; // for final arr

    // while (i < arr1.length && j < arr2.length) {
    // if (arr1[i] < arr2[j]) {
    // finalarr[k++] = arr1[i++];
    // } else {
    // finalarr[k++] = arr2[j++];
    // }
    // }

    // while (i < arr1.length) {
    // finalarr[k++] = arr1[i++];
    // }

    // while (j < arr2.length) {
    // finalarr[k++] = arr2[j++];
    // }
    // Arrays.sort(finalarr);
    // return finalarr;
    // }

    // public static void main(String[] args) {
    // int arr1[] = { 2, 8, 6, 5 };
    // int arr2[] = { 4, 7, 1, 9 };
    // int result[]=mergetwodarr(arr1, arr2);
    // for(int i=0;i<result.length;i++){
    // System.out.print(result[i]+" ");
    // }

    // }

    // -------------------------------insert element at the bottom of the stack

    // public static void pushatbottom(Stack<Integer> s, int data) {
    // if (s.isEmpty()) {
    // s.push(data);
    // return;
    // }

    // int top = s.pop();
    // pushatbottom(s, data);
    // s.push(top);
    // }

    // public static void main(String[] args) {
    // Stack<Integer> s = new Stack();
    // s.push(1);
    // s.push(2);
    // s.push(3);
    // pushatbottom(s, 4);
    // while (!s.isEmpty()) {
    // System.out.print(s.peek());
    // s.pop();
    // }

    // }

    // -----------------------------reverse string using stack

    // public static int rev_string(String val) {
    // int idx = 0;
    // Stack<Character> s = new Stack<>();
    // while (idx < val.length()) {
    // s.push(val.charAt(idx));
    // idx++;
    // }

    // StringBuilder result = new StringBuilder(" ");
    // while (!s.isEmpty()) {
    // char curr = s.pop();
    // result.append(curr);
    // }
    // return result.toString;

    // }

    // public static void main(String[] args) {
    // String val = "sansa";
    // String finale=rev_string(val);
    // }

    // -------------------------prantehesis checker

    // public static void check(String str) {
    // int end = str.length() - 1;
    // int count = 0;
    // for (int i = 0; i < str.length(); i++) {
    // if (str.charAt(i) != str.charAt(end)) {
    // count++;
    // }
    // end--;
    // }
    // if (count >= str.length()) {
    // System.out.println("true");
    // } else {
    // System.out.println(false);
    // }
    // }

    // public static void main(String[] args) {
    // String str = "{([])}";
    // check(str);
    // }

    // -------------------------------gcd of two numbers

    // public static int gcd(int a, int b) {
    // int gcd=0;
    // for (int i = 1; i <= b && i <= a; i++) {
    // if (a % i == 0 && b % i == 0) {
    // gcd = i;
    // }
    // }
    // return gcd;
    // }

    // public static void main(String[] args) {
    // int a = 22;
    // int b = 30;
    // System.out.print(gcd(a, b));
    // }

    // -----------------------------count vowels and consonants in a string

    // public static void str(String res) {
    // int vowels = 0;
    // int consonants = 0;
    // char ch = 'a';
    // for (int i = 0; i < res.length(); i++) {
    // if ((res.charAt(i) == 'a') || (res.charAt(i) == 'e') || (res.charAt(i) ==
    // 'i') || (res.charAt(i) == 'o')
    // || res.charAt(i) == 'u') {
    // vowels++;
    // } else {
    // consonants++;
    // }
    // }
    // System.out.println("vowels in string is :" + vowels);
    // System.out.println("consonants in string is :" + consonants);

    // }

    // public static void main(String[] args) {
    // String res = "he is an elephant , and he is from venezuela";
    // str(res);
    // }

    // ----------------------------perfect sqaure of numbers

    // public static boolean per_square(int num) {
    // int curr = (int) Math.sqrt(num);
    // return curr * curr == num;
    // }

    // public static void main(String[] args) {
    // int num = 49;
    // System.out.print(per_square(num));
    // }

    // -------------------------------majority element in an array

    // public static int majorityele(int arr[]) {
    // int count = 0;
    // for (int i = 0; i < arr.length; i++) {
    // int curr = arr[i];
    // for (int j = 0; j < arr.length; j++) {
    // if (curr == arr[j]) {
    // count++;
    // }
    // }
    // if (count > arr.length / 2) {
    // return curr;
    // }
    // }
    // return 0;
    // }

    // public static void main(String[] args) {
    // int arr[] = { 4 , 8, 8, 4, 8, 6, 8, 8, 8, 2, 3 };
    // System.out.print( majorityele(arr));
    // }

    // -----------------------------------zeros end of an arr

    // public static int shift(int matrix[]) {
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
    // return 0;
    // }

    // public static void main(String[] args) {
    // int matrix[] = { 5, 0, 7, 6, 5, 4, 0, 1 };
    // int res=shift(matrix);
    // for(int i=0;i<matrix.length;i++){
    // System.out.print(matrix[i]);
    // }
    // }

    class Solution {
    public ArrayList<Integer> spirallyTraverse(int[][] matrix) {
        // code here
        int startrow = 0;
        int endrow = matrix.length - 1;
        int startcol = 0;
        int endcol = matrix[0].length - 1;
        ArrayList<Integer> result = new ArrayList<>();

        while(startrow <= endrow && startcol <= endcol){
            //top
            for(int i = startcol; i <= endcol; i++){
                result.add(matrix[startrow][i]);
            }

            //right
            for(int i = startrow + 1; i <= endrow; i++){
                result.add(matrix[i][endcol]);
            }

            //bottom
            for(int i = endcol - 1; i >= startcol; i--){
                if(startrow == endrow){
                    break;
                }
                result.add(matrix[endrow][i]);
            }

            //left
            for(int i = endrow - 1; i >= startrow + 1; i--){
                if(startcol == endcol){
                    break;
                }
                result.add(matrix[i][startcol]);
            }
            startrow++;
            startcol++;
            endrow--;
            endcol--;
        }
        return result;
    }
}

}
