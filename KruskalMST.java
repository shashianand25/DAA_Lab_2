import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class KruskalMST {
    static int[] parent = new int[100];

    static int find(int i) {
        while(parent[i] != i) {
            i = parent[i];
        }
        return i;
    }

    static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        parent[rootA] = rootB;
    }

    public static void main(String [] args) {

        int vertices = 5;

        for(int i = 0; i < vertices; i++) {
            parent[i] = i;
        }

        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 2, 3));   // A-C
        edges.add(new Edge(3, 4, 5));   // D-E
        edges.add(new Edge(0, 1, 7));   // A-B
        edges.add(new Edge(2, 4, 7));   // C-E
        edges.add(new Edge(1, 4, 9));   // B-E
        edges.add(new Edge(0, 1, 9));   // A-B outer
        edges.add(new Edge(0, 3, 12));  // A-D

        Collections.sort(edges);

        int minCost = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        for(Edge e: edges) {
            int x = find(e.src);
            int y = find(e.dest);

            if(x != y) {
                union(x,y);

                minCost+=e.weight;

                System.out.println(e.src+ "-" + e.dest + ":" + e.weight);
            }
        }
        System.out.println("Minimum Cost = " + minCost);
    }
}