/*import java.util.*;

class Solution {
    public int maximumSwap(int num) {
        //WRITE YOUR CODE HERE AND RETURN integer
        String s=Integer.toString(num);
        //char [] arr=new char [s.length()];
        char min=s.charAt(0);
        int i,minind,maxel;
        for( i=1;i<s.length();i++){
            if(min>s.charAt(i)){
                min=s.charAt(i);
                 minind=i;
            }
        }
        //System.out.println(min);
        char max=s.charAt(i);
        for(int j=i;j<s.length();j++){
            if(max<s.charAt(j)){
                max=s.charAt(j);
                 maxel=j;
            }
        }
        int temp=s.charAt(maxel);
        s.charAt(maxel)=s.charAt(minind);
        s.charAt(minind)=temp;
        
        return Integer.parseInt(s);
    }
    int [] 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(new Solution().maximumSwap(n));
    }
} */