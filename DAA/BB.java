
import java.util.*; 
 
class Item { 
    int value; 
    int weight; 
 
    Item(int value, int weight) { 
        this.value = value; 
        this.weight = weight; 
    } 
    public String toString() 
    { 
        return "[" + value + "," + weight + "]"; 
    } 
} 
 
class Node { 
    int level, profit, bound; 
    int weight; 
 
    Node(int level, int profit, int weight) { 
        this.level = level; 
        this.profit = profit; 
        this.weight = weight; 
    } 
} 
 
public class BB { 
    static Comparator<Item> itemComparator = (a, b) -> { 
        double ratio1 = (double) a.value / a.weight; 
        double ratio2 = (double) b.value / b.weight; 
        // Sorting in decreasing order of value per unit weight 
        return Double.compare(ratio2, ratio1); 
    }; 
 
    static int bound(Node u, int n, int W, Item[] arr) { 
        System.out.println("level " + u.level + " n " + n + " profit " + u.profit + " weight " + u.weight); 
        if (u.weight >= W) 
            return 0; 
 

 
 
        int profitBound = u.profit; 
        int j = u.level + 1; 
        int totalWeight = u.weight; 
 
        while (j < n && totalWeight + arr[j].weight <= W) { 
            totalWeight += arr[j].weight; 
            profitBound += arr[j].value; 
            j++; 
        } 
 
        if (j < n) 
            profitBound += (int) ((W - totalWeight) * arr[j].value / arr[j].weight); 
 
        return profitBound; 
    } 
 
    static int knapsack(int W, Item[] arr, int n) { 
        System.out.println("Before sort " + Arrays.toString(arr)); 
        Arrays.sort(arr, itemComparator); 
        PriorityQueue<Node> priorityQueue = new PriorityQueue<>((a, b) -> 
Integer.compare(b.bound, a.bound)); 
        Node u, v; 
        System.out.println("After sort " + Arrays.toString(arr)); 
 
        u = new Node(-1, 0, 0); 
        priorityQueue.offer(u); 
 
        int maxProfit = 0; 
 
        while (!priorityQueue.isEmpty()) { 
            u = priorityQueue.poll(); 
 
            if (u.level == -1) 
                v = new Node(0, 0, 0); 
            else if (u.level == n - 1) 
                continue; 
            else 
                v = new Node(u.level + 1, u.profit, u.weight); 
 
            v.profit += arr[v.level].value; 
            v.weight += arr[v.level].weight; 
 
            //System.out.println("level " + v.level + " profit " + v.profit + " weight " + v.weight); 

 
 
 
            // Compute profit of next level node.  
            // If the profit is more than maxProfit, then update maxProfit. 
            if (v.weight <= W && v.profit > maxProfit) 
                maxProfit = v.profit; 
 
            // Compute bound of next level node.  
            // If bound is more than maxProfit, then add next level node to Q. 
            v.bound = bound(v, n, W, arr); 
            System.out.println("Item included level " + v.level + " bound " + v.bound + " maxProfit " + maxProfit); 
 
            if (v.bound > maxProfit) 
                priorityQueue.offer(v); 
 
            v = new Node(u.level + 1, u.profit, u.weight); 
            v.bound = bound(v, n, W, arr); 
 
            System.out.println("Item not included level " + v.level + " bound " + v.bound + " maxProfit " + maxProfit); 
 
            if (v.bound > maxProfit) 
                priorityQueue.offer(v); 
        } 
 
        return maxProfit; 
    } 
     
    public static void main(String[] args)  
    { 
        Scanner sc=new Scanner(System.in); 
        int size = sc.nextInt(); 
        int wt = sc.nextInt(); 
 
        Item arr[] = new Item[size]; 
        for(int i=0;i<size;i++) 
            arr[i] = new Item(sc.nextInt(), sc.nextInt()); 
 
        int maxProfit = knapsack(wt, arr, size); 
        System.out.println("Maximum possible profit = " + maxProfit); 
    } 
} 