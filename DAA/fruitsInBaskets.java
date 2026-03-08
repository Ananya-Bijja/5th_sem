/*You are given two arrays of integers, fruits and baskets, each of length n, where fruits[i] represents the quantity of the ith type of fruit, and baskets[j] represents the capacity of the jth basket.
From left to right, place the fruits according to these rules:
Each fruit type must be placed in the leftmost available basket with a capacity greater than or equal to the quantity of that fruit type.
Each basket can hold only one type of fruit.
If a fruit type cannot be placed in any basket, it remains unplaced.
Return the number of fruit types that remain unplaced after all possible allocations are made.

Constraints:
--------------
n == fruits.length == baskets.length
1 <= n <= 105
1 <= fruits[i], baskets[i] <= 109


sample input /output 1
--------------------------
Enter n: 4
Enter fruits array:
1 2 3 4
Enter baskets array:
2 3 4 5
Output
Unplaced fruits count: 0


sample input/output 2
--------------------------
Enter n: 5
Enter fruits array:
2 4 6 9 12
Enter baskets array:
3 5 7 9 10
Output
Unplaced fruits count: 1

sample input/output 3
----------------------------
Enter n: 6
Enter fruits array:
5 7 8 10 12 15
Enter baskets array:
6 6 9 10 11 13
Output
Unplaced fruits count: 1
*/