package org.example.TCS;

public class QCharStringNumConversion {

    public static void main(String[] args) {


        //HOW TO CONVERT CHARACTER TO NUMBER
        char ch = 'H';
        int value = ch - 'A' + 1;
        System.out.println(value);

        //HOW TO CONVERT  NUMBER TO CHARACTER
        int num = 8;
        char ch1 = (char)('A' +num -1);
        System.out.println(ch1);


        //pro1
        covertString("A2B3C");

        char c = 'A';
        System.out.println((int)c);


    }


    /*
    8️⃣ Example TCS-Style Mixed Question

Example:

Given a string containing letters and digits.
Convert letters to their alphabet positions.
Keep digits unchanged.

Input

A2B3C

Output

1 2 2 3 3
     */


    public static void covertString(String s){


        for(int i=0;i<s.length();i++){
            char c =s.charAt(i);
            if(!Character.isDigit(c)){
                int val = c - 'A' +1;
                System.out.print(val + " ");
            }else{
                System.out.print(c+" ");
            }
        }
    }



    /*
     ---------------------------------------NOTES---------------------------------------------------
      Perfect 👍 I’ll make clean revision notes for you.
You can read them quickly before the exam and recall all the tricks used in TCS mixed string-number questions.

I’ll organize them so you can revise in 5–7 minutes.

📘 TCS NQT Coding – String, Character & Number Tricks (Revision Notes)
1️⃣ ASCII Basics

Every character has a numeric ASCII value.

Character	ASCII
'A'	65
'B'	66
'Z'	90
'a'	97
'z'	122
'0'	48
'9'	57

Example

char c = 'A';
System.out.println((int)c);

Output

65
2️⃣ Convert Character Digit → Integer

Example

'7' → 7
Trick
digit = c - '0'

Example

char c = '7';
int num = c - '0';

Used in:

sum of digits in string
numeric string problems

Example

String s = "123";

int sum = 0;

for(char c : s.toCharArray()){
    sum += c - '0';
}
3️⃣ Convert Letter → Alphabet Position

Example

A → 1
B → 2
Z → 26
Trick
value = c - 'A' + 1

Example

char c = 'H';
int pos = c - 'A' + 1;

Output

8

Used in:

encryption problems
alphabet mapping
key decoding
4️⃣ Convert Number → Letter

Example

8 → H
3 → C
Trick
(char)('A' + number - 1)

Example

int num = 8;

char c = (char)('A' + num - 1);

Output

H
5️⃣ Uppercase ↔ Lowercase Conversion

ASCII difference

a - A = 32
Lowercase → Uppercase
c = (char)(c - 32);
Uppercase → Lowercase
c = (char)(c + 32);

Better method

Character.toUpperCase(c)
Character.toLowerCase(c)
6️⃣ Important Character Methods
Check digit
Character.isDigit(c)

Example

a1b2c3
Check letter
Character.isLetter(c)
Check uppercase
Character.isUpperCase(c)
Check lowercase
Character.isLowerCase(c)
7️⃣ Important String Methods
Length
s.length()
Get character
s.charAt(i)
Convert string → char array
s.toCharArray()

Used in

frequency problems
character iteration
Substring
s.substring(start,end)

Example

HELLO

substring(1,4) → ELL
8️⃣ Digit Extraction from Number

Used in

palindrome
repeated digits
sum of digits
digit frequency

Example

while(num > 0){

    int digit = num % 10;

    num = num / 10;
}
9️⃣ Check Palindrome Number

Example

121 → palindrome
123 → not palindrome

Code

int original = num;
int reverse = 0;

while(num > 0){

    reverse = reverse * 10 + num % 10;

    num /= 10;
}

if(original == reverse)
    palindrome
🔟 Check Repeated Digits

Example

123 → valid
121 → repeated digit

Code

HashSet<Integer> set = new HashSet<>();

while(num > 0){

    int digit = num % 10;

    if(set.contains(digit))
        repeated

    set.add(digit);

    num /= 10;
}
1️⃣1️⃣ Common Problem Keywords → Technique
If Question Says	Technique
alphabet value	c - 'A' + 1
convert number to letter	(char)('A'+num-1)
digit in string	c - '0'
check palindrome	reverse number
repeated digits	HashSet
character type	Character.isDigit()
substring problem	sliding window
1️⃣2️⃣ Typical TCS Mixed Question Pattern

Example

Input

A2B3C

Output

1 2 2 3 3

Code idea

for(char c : s.toCharArray()){

    if(Character.isLetter(c))
        print(c - 'A' + 1);

    else
        print(c - '0');
}
🧠 Final Exam Strategy

When reading a long story question:

1️⃣ Identify input type

string
numbers
mixed

2️⃣ Identify operation

conversion
digit logic
conditions

3️⃣ Use loops + helper functions

✔ If you master these notes

You will be able to solve 90% of TCS story-based coding questions.
     */
}
