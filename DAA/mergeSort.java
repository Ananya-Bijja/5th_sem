import java.util.*;

class MergeSort {

    // Function to perform MergeSort on arr[l…r]
    public void mergeSort(int[] arr, int low, int high) {
        //WRITE YOUR CODE HERE
        if(low>=high) return;
        int mid=(low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    void merge(int [] arr,int left,int mid,int right){
        int il=0;
        int ir=0;
        int s1=mid-left+1;
        int s2=right-mid;
        int k=left;
        int leftarr[]=new int[s1];
        int rightarr[]=new int[s2];
        for(int i=0;i<s1;i++){
            leftarr[i]=arr[left+i];
            
        }
        for(int i=0;i<s2;i++){
            rightarr[i]=arr[mid+1+i];
            
        }
        while(il<s1 && ir<s2){
            if(rightarr[ir]<=leftarr[il]){
                arr[k++]=rightarr[ir++];
            }
            else{
                                arr[k++]=leftarr[il++];

            }
        }
         while(il<s1 ){
                arr[k++]=leftarr[il++];
        }
         while( ir<s2){
            
                arr[k++]=rightarr[ir++];
            
        }
    }
}

public class mergeSort{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        MergeSort sorter = new MergeSort();
        sorter.mergeSort(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

