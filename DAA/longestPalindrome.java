import java.util.*;

class longestPalindrome {
    
    public int longestPalindrome(String s) {
       //WRITE YOUR CODE HERE AND RETURN THE LONGEST PALINDROME LENGTH
       if(s.length()==1) return 1;
       List<Character> l=new ArrayList<Character>();
       for(int i=0;i<s.length();i++){
           l.add(s.charAt(i));
       }
       Collections.sort(l);
       int c=1;
       int tc=0;
       boolean oneodd=false;
       for(int i=0;i<l.size()-1;i++){
           if(l.get(i)!=l.get(i+1)){
               if(c%2==0){
                   tc+=c;
                   c=0;
               }
               else if(!oneodd && c==1){
                   oneodd=true;
                   tc+=1;
               }
               else if(c>1) tc+=c-1;
               
           }
           else{
               c++;
           }
       }
       if(l.get(l.size()-1)==l.get(l.size()-2)){
           c++;
           tc+=c;
       }
       return tc;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the input string
        String s = sc.nextLine();

        // Call your solution class
        longestPalindrome sol = new longestPalindrome();
        int result = sol.longestPalindrome(s);

        // Print the result
        System.out.println(result);
    }
}
