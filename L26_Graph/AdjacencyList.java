import java.util.*;

public class AdjacencyList {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }
    public static void main(String[] args) {
        /*
                        (5)
                    0 ------ 1
                            / \
                       (1) /   \ (3)
                          /     \
                         2 ----- 3
                         |   (1)
                    (2)  |
                         |
                         4
        */
       int V = 5;
       @SuppressWarnings("unchecked")
       ArrayList<Edge> graph[] = new ArrayList[V];  // null -> empty ArrayList

       // at first graph store nothing so it contains null then we put empty ArrayList
       for(int i=0; i<V; i++) {
        graph[i] = new ArrayList<>();
       }

       // O - vertex
       graph[0].add(new Edge(0, 1, 5));

       // 1 - vertex
       graph[1].add(new Edge(1, 0, 5));
       graph[1].add(new Edge(1, 2, 1));
       graph[1].add(new Edge(1, 3, 3));

       // 2 - vertex
       graph[2].add(new Edge(2, 1, 1));
       graph[2].add(new Edge(2, 3, 1));
       graph[2].add(new Edge(2, 4, 2));

       // 3 - vertex
       graph[3].add(new Edge(3, 1, 3));
       graph[3].add(new Edge(3, 2, 1));
       
       // 4 - vertex
       graph[4].add(new Edge(4, 2, 2));


       // 2's neightbours
       for(int i=0; i<graph[2].size(); i++) {
            Edge e = graph[2].get(i);   // src, dest, wt
            System.out.println(e.dest);
       }
       System.out.println();

       // 3's neightbours
       for(int i=0; i<graph[3].size(); i++) {
            Edge e = graph[3].get(i);   // src, dest, wt
            System.out.println(e.dest);
       }
       System.out.println();

       // 1's neightbours
       for(int i=0; i<graph[1].size(); i++) {
            Edge e = graph[1].get(i);   // src, dest, wt
            System.out.println(e.dest);
       }
    }
}