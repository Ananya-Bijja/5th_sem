/*Imagine you are working on a string manipulation project, and you need to 
find all possible ways to split a given string into non-overlapping substrings. 

These substrings should be enclosed in curly braces {}, and you want to 
list all possible combinations of how the string can be divided.

Write a program that takes a string as input and returns all possible ways to 
group non-overlapping substrings within curly braces.

Input Format:
---------------
Line-1: A single string s consisting of lowercase or uppercase letters, numbers, 
        or punctuation.

Output Format:
---------------
Line-1 to n: Print all possible combinations of non-overlapping substrings, 
             each combination enclosed in curly braces {}.

Sample Input-1: 
---------------
abcd

Sample Output-1:
----------------
{abcd}
{abc}{d}
{ab}{cd}
{ab}{c}{d}
{a}{bcd}
{a}{bc}{d}
{a}{b}{cd}
{a}{b}{c}{d}

Sample Input-2: 
----------------
kmit

Sample Output-2:
-----------------
{kmit}
{kmi}{t}
{km}{it}
{km}{i}{t}
{k}{mit}
{k}{mi}{t}
{k}{m}{it}
{k}{m}{i}{t}
*/

import java.util.*;
class nonoverlapping{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        overlap(s,0,"");
    }
    static void overlap(String s,int start, String built){
        if(start==s.length()){
            System.out.println(built);
            return;
        }
        for(int end=s.length();end>start;end--){
            String sub=s.substring(start,end);
            String toPrint=built+"{"+sub+"}";
            overlap(s,end,toPrint);
        }
    }
}