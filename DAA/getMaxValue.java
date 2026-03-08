/*import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution {
    
    // Method to add an edge between two vertices
    public static void addEdge(List<List<Integer>> adj, int i, int j) {
        //WRITE YOUR CODE HERE
        adj.get(i).add(j);
        adj.get(j).add(i);
    }

    // Method to display the adjacency list
    public static void displayAdjList(List<List<Integer>> adj) {
        //WRITE YOUR CODE HERE
        for(int i=0;i<adj.size();i++){
            System.out.print(i+": ");
            for(int j:adj.get(i)){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of vertices and edges
        int V = sc.nextInt();
        int E = sc.nextInt();

        // Initialize adjacency list
        List<List<Integer>> adj = new ArrayList<>(V); 
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Input edges and update the adjacency list
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            addEdge(adj, u, v);
        }

        // Display the adjacency list
        displayAdjList(adj);
    }
} */