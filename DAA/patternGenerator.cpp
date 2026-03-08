/*You are tasked with building a number pattern generator that 
prints a zigzag sequence of squares and cubes based on a simple rule:

For a given integer N, print a pattern of N rows such that:
	- Each row contains exactly as many numbers as the row number.
	- The numbers printed are based on the natural numbers starting 
	from 1, used sequentially across the pattern.
	- For odd-numbered rows (1st, 3rd, 5th, ...), print the square of 
	the numbers in increasing order.
	- For even-numbered rows (2nd, 4th, 6th, ...), print the cube 
	of the numbers in decreasing order.
	
Input:
------
A single integer N

Output:
-------
Print N rows according to the zigzag square-cube 
pattern rule.

Sample Input
-------------
4

Sample Output
--------------
1
27 8
16 25 36
1000 729 512 343 */

#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
void pattern(int n)
{
    int idx=1;
    for (int i=1;i<=n;i++)
    {
        if (i%2==0)
        {
            vector<int> v(i);
            for (int j=0;j<i;j++)
            {
                v.push_back(idx*idx*idx);
                idx++;
            }
            sort(v.begin(),v.end());
            for (int k=v.size()-1;k>=0;k--)
            {
                if (v[k]!=0)
                {
                cout << v[k] << " ";
                }
            }
        }
        else
        {
            for (int k=0;k<i;k++)
            {
                cout << idx*idx << " ";
                idx++;
            }
        }
        cout << "\n";
    }
}
int main()
{
    int n;
    cin >> n;
    pattern(n);
}