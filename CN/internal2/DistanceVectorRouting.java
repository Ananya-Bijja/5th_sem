import java.util.Scanner;

public class DistanceVectorRouting {
    static final int INF=9999;
    static final int MAX_NODE=10;
    static void initialize(int nodes,int [][] cost, int [][] dist, int[][] nexthop){
        for (int i = 0; i < nexthop.length; i++) {
            for (int j = 0; j < nexthop.length; j++) {
                dist[i][j]=cost[i][j];
                if(cost[i][j]!=INF && i!=j){
                    nexthop[i][j]=j;

                }
                else{
                    nexthop[i][j]=-1;
                }
            }
        }
    }
    static void distancerouting(int nodes,int [][] cost, int [][] dist, int[][] nexthop){
        boolean updated;
        do{
            updated=false;
            for (int i = 0; i < nexthop.length; i++) {
                for (int j = 0; j < nexthop.length; j++) {
                    for (int k = 0; k < nexthop.length; k++) {
                        if(dist[i][j]>dist[i][k]+dist[k][j]){
                            dist[i][j]=dist[i][k]+dist[k][j];
                            updated=true;
                            nexthop[i][j]=k;
                        }
                    }
                }
            }
        }while(updated);
    }
    static void print(int nodes,int [][] cost, int [][] dist, int[][] nexthop){
        for (int i = 0; i < nexthop.length; i++) {
            System.out.println("for node "+i);
            System.out.println("destination\t"+"nexthop\t"+"distance\n");
            for (int j = 0; j < nexthop.length; j++) {
                if(dist[i][j]==INF){
                    System.out.println(j+"\t\t-\t\tdistance");
                }
                else{
                    System.out.println(j+"\t"+nexthop[i][j]+"\t"+dist[i][j]+"\n");
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nodes=sc.nextInt();
        int cost[][]=new int[nodes][nodes];
        int dist[][]=new int[nodes][nodes];
        int nexthop[][]=new int[nodes][nodes];
        for(int i=0;i<nodes;i++){
            for (int j = 0; j < nodes; j++) {
                cost[i][j]=sc.nextInt();
            }
        }
        initialize(nodes, cost, dist, nexthop);
        distancerouting(nodes, cost, dist, nexthop);
        print(nodes, cost, dist, nexthop);
    }
}
