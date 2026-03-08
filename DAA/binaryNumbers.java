/*\Salman is given two binary numbers as strings B1 and B2 respectively.
He is new to binary number system. Now, you need to help Salman,
to add these binary numbers and print the resultant binary number as string.

Input Format:
-------------
Two space seprataed string, binary strings B1 and B2.

Output Format:
--------------
Print the String, resultant binary string


Sample Input-1:
---------------
1010110
11101011

Sample Output-1:
----------------
101000001


Sample Input-2:
---------------
101010
10101

Sample Output-2:
----------------
111111 */

import java.util.*;
class Solution{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String t=sc.nextLine();
        int i=s.length()-1;
        int j=t.length()-1;
        char carry='0';
        int len=(Math.max(i,j)+2);
        int k=len-1;
        char arr[]=new char[Math.max(i,j)+2];
        while(i>=0 && j>=0){
            if(s.charAt(i)=='0' && t.charAt(j)=='0'){
                if(carry=='1') arr[k]='1';
                else arr[k]='0';
                carry='0';
            }
            else if((s.charAt(i)=='1' && t.charAt(j)=='0') || (s.charAt(i)=='0' && t.charAt(j)=='1')){
                if(carry=='1') {
                    arr[k]='0';
                    carry='1';
                }
                else{
                    arr[k]='1';
                    carry='0';
                }
                //carry='0';
            }
            else{
                if(carry=='1'){
                    arr[k]='1';
                    carry='1';
                }
                else{
                    arr[k]='0';
                    carry='1';
                }
                
            }
            i--;
            j--;
            k--;
            
        }
        while(i>=0){
            if(carry=='1'){
                if(s.charAt(i)=='0'){
                    arr[k]='1';
                    carry='0';
                }
                else{
                    arr[k]='0';
                    carry='1';
                }
            }
            else{
                if(s.charAt(i)=='0'){
                    arr[k]='0';
                    carry='0';
                }
                else{
                    arr[k]='1';
                    carry='0';
                }
            }
            i--;
            k--;
        }
        while(j>=0){
            if(carry=='1'){
                if(t.charAt(j)=='0'){
                    arr[k]='1';
                    carry='0';
                }
                else{
                    arr[k]='0';
                    carry='1';
                }
            }
            else{
                if(t.charAt(j)=='0'){
                    arr[k]='0';
                    carry='0';
                }
                else{
                    arr[k]='1';
                    carry='0';
                }
            }
            k--;
            j--;
        }
         if (carry == '1') {
            arr[k] = '1';
        } else {
            k++; 
        }
        String cute=new String(arr);
        System.out.println(cute);
         for(int l=k;l<arr.length;l++)
         System.out.print(arr[l]);
        
        
    }
} 