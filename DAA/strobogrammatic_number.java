import java.util.*;
class strobogrammatic_number{
    static char [][] pairs={{'1','1'},{'6','9'},{'8','8'},{'9','6'}};
    public static void main(String [] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    strobogrammatic(n);
    }
    static void strobogrammatic(int n){
        
        System.out.print(helper(n,n));
    }
    static List<String> helper(int n,int m){
        if(n==0) return  Arrays.asList("");
        if(n==1) return  Arrays.asList("0","1","8");
        List<String> l=helper(n-2,m);
        List<String> res=new ArrayList<>();
        
        for(int i=0;i<l.size();i++){
            String str=l.get(i);
            if(n!=m) res.add("0"+str+"0");
            for(char [] ch: pairs){
                res.add(ch[0]+str+ch[1]);
            }
        }
        Collections.sort(res);
        return res;
    }
}