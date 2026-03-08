import java.util.Scanner;

public class LeakyBucket {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int bucketsize,output,input,stored=0,time;
        bucketsize=sc.nextInt();
        output=sc.nextInt();
        time=sc.nextInt();
        while(time-- >0){
            input=sc.nextInt();
            if(stored+input>=bucketsize){
                System.out.println("dropped "+((stored+input)-bucketsize));
                stored=bucketsize;
            }
            else{
                stored+=input;
            }
            System.out.println("current+ "+stored);
            if(stored>=output){
                stored-=output;
                System.out.println("out"+output);
            }
            else{
                System.out.println("out"+stored);
                stored=0;
            }
             System.out.println("current after sending "+stored);
        }
    }
}
