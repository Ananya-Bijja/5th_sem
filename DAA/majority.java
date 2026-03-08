/*import java.util.*;

class MajorityElement {
    public int majorityElement(int[] nums) {
        //WRITE YOUR CODE HERE AND RETURN MAJORITY ELEMENT
        return majority(nums,0,nums.length-1);
    }
    int majority(int [] nums,int l,int h){
        if(l==h) return nums[l];
        int mid=l+(h-l)/2;
        int left=majority(nums,l,mid);
        int right=majority(nums,mid+1,h);
        if(left==right) return left;
        int lc=counting(nums,l,h,left);
        int rc=counting(nums,l,h,right);
        int result=(lc>rc)?left:right;
        return result;
    }
    int counting(int [] nums,int l,int h,int major){
        int c=0;
        for(int i=l;i<=h;i++) if(nums[i]==major) c++;
        return c;
    }
    
}

public class Solution{   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        
        MajorityElement solution = new MajorityElement();
        System.out.println(solution.majorityElement(nums));
    }
} */