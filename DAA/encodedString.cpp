/*Given a string S in encoded form, and  an integer array indices[] of string length.

You need to find the decoded form of String S, 
by moving each character at ith position in S, to indices[i] position in decoded string.
and then print the decoded string.

Input Format:
-------------
Line-1 -> A String S, enocded string of length L
Line-2 -> L space separated integers indices[], where 0 <=indices[i] < L 

Output Format:
--------------
Print a String, decoded string.


Sample Input-1:
---------------
aeilmmor
6 1 5 7 2 0 3 4

Sample Output-1:
----------------
memorial

Explanation:
---------------
Given String, aeilmmor
a e i l m m o r
6 1 5 7 2 0 3 4
after shifting,	memorial


Sample Input-2:
---------------
aidin
4 3 2 0 1

Sample Output-2:
----------------
india

Explanation-2:
---------------
Given String, aidin
a i d i n
4 3 2 0 1
after shifting,	india
 */

 #include<iostream>
#include<vector>
using namespace std;
string decode(string s,vector<int> arr);
int main(){
    
        string s;
    int n;
    cin>>s;
    n=s.size();
    vector<int> arr;
    for(int i=0;i<n;i++){
        int a;
        cin>>a;
        arr.push_back(a);
    }
    string ans=decode(s,arr);
    cout<<ans;
}
string decode(string s,vector<int> arr){
    int n=arr.size();
    vector<char> res (n,0);
    for(int i=0;i<n;i++){
        res[arr[i]]=s[i];
    }
    string ans="";
    for(int i=0;i<n;i++) ans+=res[i];
    return ans;
}