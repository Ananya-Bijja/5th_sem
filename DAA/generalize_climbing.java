import java.util.*;
class generalize_climbing{
    static int climb(int n,int m){
        if(n==0) return 1;
        if(n<0) return 0;
        int t=0;
        for(int i=1;i<=m;i++){
            t+=climb(n-i,m);
        }
        return t;

    }
    public static void main(String [] args){
        int n=5;
        int m=4;
        System.out.println(climb(n,m));
    }
   
}