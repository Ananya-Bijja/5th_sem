import java.util.*;


public class Maze {
    private int size;  
    Maze(int N) 
    { 
        this.size = N; 
    } 
    boolean solveMaze(int [][] maze){
    if(maze[0][0]==0 || maze[size-1][size-1]==0){
        return false;
    }
    return dfs(maze,0,0);
  }
  boolean dfs(int [][] maze,int row,int col){
    if(row==size-1 && col==size-1 && maze[row][col]==1){
        return true;
    }
    if(row>=0 && col>=0 && row<size && col<size && maze[row][col]==1){
        if(dfs(maze,row+1,col))
        return true;
        if(dfs(maze,row,col+1))
        return true;

        return false;
    }
    return false;
  }
public static void main(String args[])  
 {  
  Scanner sc=new Scanner(System.in); 
  int n=sc.nextInt(); 
  Maze m = new Maze(n);  
  int maze[][] = new int[n][n]; 
  for(int i=0;i<n;i++) 
   for(int j=0;j<n;j++) 
    maze[i][j]=sc.nextInt(); 
  System.out.println(m.solveMaze(maze));  
 } 
    
}