/*You are given an undirected graph represented by vertices and edges. 
Your task is to implement Breadth-First Search (BFS) traversal from a given starting vertex. 
The graph is represented using an adjacency list, and you need to traverse the graph starting from a specified vertex.

Input Format:
--------------
Line-1: An integer V, the number of vertices.
Line-2: An integer E, the number of edges.
Line-3 to E: The next E lines contain two integers source and destination, representing an edge between the two vertices in the graph.
Line-E+1: The starting vertex S from which BFS traversal should begin.

Output Format:
---------------
Line-1: Print the vertices visited in BFS order starting from the given vertex S.

Constraints:
------------
*1 ≤ V ≤ 100
*0 ≤ E ≤ V * (V - 1)
*0 ≤ source, destination, S < V

Sample Input-1:
---------------
5
8
0 1
0 4
1 0
1 2
1 3
1 4
2 3
3 4
0

Sample Output-1:
-----------------
0 1 4 2 3 

Sample Input-2:
---------------
4
4
0 1
0 2
1 3
2 3
2

Sample Output-2:
----------------
2 0 3 1 
 */

 import java.util.*;

class Graph {
    private int numVertices;
    private List<Integer>[] adjList;

    public Graph(int numVertices) {
        this.numVertices = numVertices;
        adjList = new LinkedList[numVertices];
        for (int i = 0; i < numVertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Method to add an edge to the graph
    public void addEdge(int source, int destination) {
        adjList[source].add(destination);  // For directed graph
        adjList[destination].add(source);  // For undirected graph
    }

    // BFS traversal method
    public void BFS(int startVertex) {
        //WRITE YOUR CODE HERE
        boolean [] visited=new boolean[numVertices];
        Queue<Integer> q=new LinkedList<Integer>();
        q.add(startVertex);
        visited[startVertex]=true;
        while(!q.isEmpty()){
            int c =q.poll();
            System.out.print(c+" ");
            for(int i:adjList[c]){
                if(!visited[i]){
                    visited[i]=true;
                    q.add(i);
                }
            }
        }
    }
}

class bfs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number of vertices and edges
        int V = sc.nextInt();
        int E = sc.nextInt();
        
        Graph graph = new Graph(V);

        // Read the edges
        for (int i = 0; i < E; i++) {
            int source = sc.nextInt();
            int destination = sc.nextInt();
            graph.addEdge(source, destination);
        }

        // Read the starting vertex for BFS
        int startVertex = sc.nextInt();
        
        //System.out.println("Breadth-First Traversal (starting from vertex " + startVertex + "):");
        graph.BFS(startVertex);
    }
}
