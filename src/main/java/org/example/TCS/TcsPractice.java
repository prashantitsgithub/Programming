package org.example.TCS;
import java.util.*;

public class TcsPractice {
    public static void main(String[] args) {
//
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter: ");
//        int n= sc.nextInt();
//
//        int[] arr = new int[n];
//
//        for(int i=0;i<n;i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(SecondLargest(arr));

//        System.out.println("Enter String: ");
//        String s = sc.nextLine().toLowerCase();
//        vowelConsonants(s);



        //✅ Question 3 – Rotate Matrix 90° Clockwise

//        System.out.println("Enter number of rows & columns:");
//        int n = sc.nextInt();
//
//        int[][] arr =new int[n][n];
//        System.out.println("Enter element: ");
//        for(int i=0;i<n;i++){
//            for(int j=0;j<n;j++){
//                arr[i][j] = sc.nextInt();
//            }
//        }
//
//        rotateArray(arr);

        //✅ Question 4 – Fibonacci (Recursion)
//       fibonacci_recursion1(0,1,10);
//       fibonacci_with_DP(10);







//        int[] arr = {-2,1,-3,4,-1,8};
//        maxSubarray(arr);


        //rotate an array by k position
        int[] arr = {2,3,-5,5,-5,1,4};
//        int k=2;
//        reverseArray(arr,k);


//        moveToRight(arr);

        subArrayEqualsK(arr,5);
    }

    //✅ Question 1 – Second Largest Distinct Element
    public static int SecondLargest(int []arr){

        Integer largest = null;
        Integer secondLargest = null;

        for(int num : arr){
            if(largest == null ||num > largest){
                secondLargest=largest;
                largest=num;
            }else  if(num!=largest && (secondLargest==null || num>secondLargest)){
                secondLargest=num;
            }
        }
        return secondLargest == null ? -1: secondLargest;
    }


    //✅ Question 2 – Count Vowels & Consonants
    public static void vowelConsonants(String s){
        int vowel =0;
        int consonants = 0;

        for(char ch : s.toCharArray()){
            if(Character.isLetter(ch)){
            if("aeiou".indexOf(ch)!=-1){
                vowel++;
            } else{
                consonants++;
            }

            }
        }
        System.out.println("vowels: "+vowel);
        System.out.println("consonants: "+consonants);
    }


    //✅ Question 3 – Rotate Matrix 90° Clockwise
    public static void rotateArray(int[][] arr){

        int n=arr.length;
        for(int i=0;i< n;i++){
            for (int j = n - 1; j >= 0; j--){
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }

//print fibonnaci
    public static void fibonacci_recursion(int n){
//        if(n<=1){
//            return n;
//        }
//
//        return fibonacci_recursion(n-1)+fibonacci_recursion(n-2);
//        int a=0;
//        int b=1;
//        for(int i=0;i<n;i++){
//            System.out.println(a);
//            int c=a+b;
//            a=b;
//            b=c;
//        }


    }
    public static void fibonacci_recursion1(int a, int b, int n){
        if(n<=1){
            return ;
        }
        System.out.print(a+" ");
        int c=a+b;
        fibonacci_recursion1(b,c,n-1);
    }

    public static void fibonacci_with_DP(int n){
        int[] dp = new int[n];
        dp[0]=0;
        dp[1]=1;

        for(int i=2;i< dp.length;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }

        System.out.println(Arrays.toString(dp));
    }



    //4️⃣ Count Frequency of Elements

    public static void frequncyCount(int[]arr){
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : arr){
                map.put(num, map.getOrDefault(num,0)+1);

        }

        for(int num : map.keySet()){
            System.out.println(num + " Frequency: "+ map.get(num));
        }
    }


    //✅ 3️⃣ Maximum Subarray Sum (Kadane – VERY COMMON IN TCS)

    public static void maxSubarray(int []arr) {

        int cur = arr[0];
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            cur = Math.max(arr[i], cur + arr[i]);
            max = Math.max(cur, max);
        }
        System.out.println(max);
    }




    public static boolean checkSubArray(int[] arr1, int[] arr2){

        if(arr2.length > arr1.length){
            return false;
        }

        for(int i=0;i<=arr1.length-arr2.length;i++){

            int j;
            for( j=0;j<arr2.length;j++) {
                if (arr1[i + j] != arr2[j]) {
                    break;
                }
            }
            if(j==arr2.length) {
                return true;
            }
        }
        return false;
    }

    //  reverse an array by k position


    static void swap(int []arr, int start, int end){
        while(start<end){
            int temp =start;
            start = end;
            end =temp;
            start++;
            end--;
        }
    }
    public static void reverseArray(int []arr, int k){

        for(int i=0;i<arr.length;i++){
            swap(arr,0,k-1);
            swap(arr,k,arr.length);
        }

        for(int i=0;i<arr.length;i++){
            swap(arr,0, arr.length);
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }


    //move all zeros to right


    public static void moveToRight(int []arr){

        int left=0;
        for(int rigth=0;rigth<arr.length;rigth++){

            if(arr[rigth] !=0){
                int temp = arr[rigth];
                arr[rigth] = arr[left];
                arr[left] = temp;
                left++;
            }

        }
        System.out.println(Arrays.toString(arr));
    }



    ////move all zeros to right


        public static void moveToLeft(int []arr){

            int j= arr.length-1;
            for(int i=arr.length-1;i>=0;i--){

                if(arr[i] !=0){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    j--;
                }

            }
            System.out.println(Arrays.toString(arr));
        }


        //continuos subbArray sum equals to k
    public static void subArrayEqualsK(int []arr,int k){
            int[] prefix = new int[arr.length];


            int previous =0;

            for(int i=0;i< arr.length;i++){
                prefix[i]=arr[i]+previous;
                previous = prefix[i-1];

            }
        System.out.println(Arrays.toString(prefix));
    }
}