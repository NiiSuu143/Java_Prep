import java.util.*;

public class DFS_Traversal {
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

    // create graph
    public static void createGraph(ArrayList<Edge> graph[]) {
        // first need to add empty ArrayList to array graph[]
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }

    // DFS(Depth First Search) -> O(n) or O(V+E)
    public static void dfs(ArrayList<Edge> graph[], int curr, boolean visited[]) {
        // visit the curr 
        System.out.print(curr+" ");
        visited[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!visited[e.dest]) {
                dfs(graph, e.dest, visited);
            }
        }

    }

    // hasPath -> O(V+E) or O(n)
    public static boolean hasPath(ArrayList<Edge> graph[], int src, int dest, boolean visited[]) {
        if(src == dest) {
            return true;
        }

        // visit curr
        int curr = src;
        visited[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            // e.dest = neighbour
            if(!visited[e.dest] && hasPath(graph, e.dest, dest, visited)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
         /*

                1 ----- 3
               /        | \
              0         |  5 -- 6
               \        | /
                2 ----- 4

        */

        int V = 7;
        @SuppressWarnings("unchecked")
        // array of ArrayList
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        int curr = 0;
        dfs(graph, curr, new boolean [V]);  // O 1 3 4 2 5 6
        System.out.println();

        // hasPath
        System.out.println(hasPath(graph, 0, 5, new boolean[V]));

    }
}


