/*import java.util.*;
class Solution {
	public int maxProfit(int prices[]) {
        //WRITE YOUR CODE HERE
        int maxim=Integer.MIN_VALUE;
            int minsofar=Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            if(minsofar>prices[i]){
                minsofar=prices[i];
            }
            maxim=Math.max(maxim,prices[i]-minsofar);
        }
        return maxim;
    }

	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String[] ar = sc.nextLine().split(" ");
        int n = ar.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(ar[i]);
        }
		System.out.println(new Solution().maxProfit(arr));
	}
} */