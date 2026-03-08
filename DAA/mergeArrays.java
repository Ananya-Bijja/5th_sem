/*Given two sorted arrays arr1 and arr2 of sizes m and n, merge them without using extra space such that after merging, the first array (arr1) contains the first n smallest elements and the second array (arr2) contains the next m elements in sorted order. 
You are not allowed to use any extra space, i.e., the merging should be done in-place.

Input Format:
--------------
Line-1: Space separated two integers m and n, represents size of each array.
Line-2: A sorted integer array arr1 of length m
Line-3: A sorted integer array arr2 of length n 

Output Format:
---------------
Line-1: arr1 containing the smallest m elements
Line-2: arr2 containing the remaining elements in sorted order

Constraints:
-------------
No extra space (except a few variables for swapping).

Sample Input-1:
----------------
4 3
1 4 8 10
2 3 9

Sample Output-1:
-----------------
1 2 3 4
8 9 10

Sample Input-2:
----------------
3 5
1 5 9
2 4 6 8 10

Sample Output-2:
-----------------
1 2 4
5 6 8 9 10 */

import java.util.*;

public class mergeArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] a1 = new int[m];
        int[] a2 = new int[n];
        for (int i = 0; i < m; i++) a1[i] = sc.nextInt();
        for (int i = 0; i < n; i++) a2[i] = sc.nextInt();
        for (int i = 0; i < m; i++) {
            if (a1[i] > a2[0]) {
                int temp = a1[i];
                a1[i] = a2[0];
                int k;
                for (k = 1; k < n && a2[k] < temp; k++) {
                    a2[k - 1] = a2[k];
                }
                a2[k - 1] = temp;
            }
        }
        for (int i = 0; i < m; i++) System.out.print(a1[i] + " ");
        System.out.println();
        for (int i = 0; i < n; i++) System.out.print(a2[i] + " ");
    }
}