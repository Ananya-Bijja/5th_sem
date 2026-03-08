/*
There is a long table with a line of plates and candles arranged on top of it. 
You are given a 0-indexed string s consisting of characters '*' and '|' only, where a '*' represents a plate and
a '|' represents a candle.

You are also given a 0-indexed 2D integer array queries where queries[i] = [lefti, righti] denotes the substring s[lefti...righti] (inclusive). 
For each query, you need to find the number of plates between candles that are in the substring. A plate is considered between candles if there is at least one candle to its left and at least one candle to its right in the substring.

For example, s = "||**||**|*", and a query [3, 8] denotes the substring "*||**|".
The number of plates between candles in this substring is 2, as each of the two plates has at least one candle in the substring to its left and right.
Return an integer array answer where answer[i] is the answer to the ith query.

sample Input/Ouput 1
---------------------
Enter string s (only '|' and '*'): **|**|***|
Enter number of queries: 2
Enter queries (left right):
2 5
5 9
Expected Output
-------------------
[2, 3]
sample Input/Output 2
---------------------
Enter string s (only '|' and '*'): ||**||**|*
Enter number of queries: 2
Enter queries (left right):
3 8
0 8
Expected Output
-------------------
[2, 4]
sample Input/Ouput 3
---------------------
Enter string s (only '|' and '*'): ******
Enter number of queries: 1
Enter queries (left right):
0 5
Expected Output
---------------
[0]
sample Input/Output 3
---------------------
Enter string s (only '|' and '*'): |*|*|*|
Enter number of queries: 4
Enter queries (left right):
0 6
0 2
2 4
4 6
Expected Output
---------------
[3, 1, 1, 1]


*/