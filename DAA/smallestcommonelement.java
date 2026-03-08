/*import java.util.*;
class Solution{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int arr [][]=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(smallest(arr));
        
    }
    static int smallest(int [][] arr){
        for(int el:arr[0]){
            int c=1;
            for(int i=1;i<arr.length;i++){
                if(bs(arr[i],0,arr[i].length-1,el)){
                    c++;
                }
            }
            if(c==arr.length){
                return el;
            } 
        }
        return -1;
    }
    static boolean bs(int [] arr,int l,int h,int target){
        int mid=-1;
        while(l<=h){
            mid=l+(h-l)/2;
            if(arr[mid]==target){
                return true;
            }
            else if(arr[mid]>target){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
            
        }
        return false;
    }
} */