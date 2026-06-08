package org.example;

public class BufferReaderInput {
    /*

    ------------HOW TO USE BUFFER READER TO TAKE INPUT-------------------
    PREFER TO USE BUFFER INSTEAD SCANNER WHEN INPUT SIZE IS >N^6 (123456, 1000000)
    ELSE FOR BELOW RAGE SCANNER ALWAYS FINE
    
    Good thinking 👍 Knowing both Scanner and BufferedReader is smart. I’ll teach you BufferedReader from zero, only what is useful for TCS/NQT coding.

We’ll go step-by-step.

1️⃣ What is BufferedReader

BufferedReader is a faster input method in Java.

It reads whole lines as strings, then you convert them to numbers if needed.

So the process is usually:

read line → convert to int / array / string
2️⃣ Basic Syntax

First you must import:

import java.io.*;

Then create the object:

BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

This line connects your program to keyboard input.

3️⃣ Read a Single Integer

With Scanner:

int n = sc.nextInt();

With BufferedReader:

int n = Integer.parseInt(br.readLine());

Explanation:

Part	Meaning
br.readLine()	reads input as string
Integer.parseInt()	converts string → integer
4️⃣ Read a String
String s = br.readLine();

Example input:

HELLO

Output:

System.out.println(s);
5️⃣ Read Multiple Numbers in One Line

Example input:

1 2 3 4 5

You must split the string.

Code:

String[] parts = br.readLine().split(" ");

Now convert to integers.

int[] arr = new int[parts.length];

for(int i=0;i<parts.length;i++){
    arr[i] = Integer.parseInt(parts[i]);
}
6️⃣ Full Example (Array Input)

Input:

5
1 2 3 4 5

Code:

import java.io.*;

class Main{
    public static void main(String[] args) throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];

        String[] parts = br.readLine().split(" ");

        for(int i=0;i<n;i++){
            arr[i] = Integer.parseInt(parts[i]);
        }

        for(int x : arr){
            System.out.print(x+" ");
        }
    }
}
7️⃣ Reading Mixed Input

Example input:

5
HELLO

Code:

int n = Integer.parseInt(br.readLine());
String s = br.readLine();
8️⃣ Important Difference
Scanner	BufferedReader
nextInt()	Integer.parseInt(br.readLine())
next()	br.readLine()
easy	faster
9️⃣ One Thing You Must Remember

BufferedReader requires:

throws Exception

or try-catch.

Example:

public static void main(String[] args) throws Exception
🔟 BufferedReader Template (Good for NQT)

You can memorize this.

import java.io.*;
import java.util.*;

class Main{
    public static void main(String[] args) throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        String[] parts = br.readLine().split(" ");

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = Integer.parseInt(parts[i]);
        }
    }
}
1️⃣1️⃣ When to Use BufferedReader in NQT

Use it when input is like:

100000
1 2 3 4 5 ...

But again, Scanner usually works fine.

1️⃣2️⃣ Simple Rule
Situation	Use
learning / small input	Scanner
large input	BufferedReader
     */
}
