/*A school kid named John Doe, wants to find the value of N^P
Pth power of a number N.

You will be given two integers N and P.
Your task is to help John DOe to find the value of N^P.

NOTE:
---------
Value of N and P can be both positive and negative


Input Format:
-------------
Line-1: Two integers N and P, where N is the number and P is the power

Output Format:
--------------
Line-1: Print a float number, N power P


Sample Input-1:
---------------
3 2

Sample Output-1:
----------------
9.000000


Sample Input-2:
---------------
2 -3

Sample Output-2:
----------------
0.125000
 */

/*import java.util.*;
class Solution {
    static float helper(float x,int y){
        //WRITE YOUR CODE HERE
		if(y==0) return 1;
		if(y==1) return x;
		
		if(y%2==0) return helper(x,y/2)*helper(x,y/2);
		else return x*helper(x,y/2)*helper(x,y/2);
    }
	static float power(float x, int y)
	{
	    //System.out.println(helper(x,-y));
		if(y<0) return 1/helper(x,-y);
		else return helper(x,y);
	}
	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		float K = sc.nextFloat();
		int N = sc.nextInt();
		System.out.printf("%f", power(K, N));
	}
} */