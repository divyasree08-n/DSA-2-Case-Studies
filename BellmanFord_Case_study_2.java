import java.util.*;

class EDGE {
    int u, v;
    int weight;

    EDGE(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.weight = w;
    }
}

public class BellmanFord_Case_study_2 {

    static int[] bellmanFord(int n, List<EDGE> edges, int source) {

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[source] = 0;

        // V-1 Relaxations
        for (int iter = 0; iter < n - 1; iter++) {

            // TODO 1: Scan all edges and relax
            for (EDGE e : edges) {

                if (dist[e.u] != Integer.MAX_VALUE &&
                    dist[e.u] + e.weight < dist[e.v]) {

                    dist[e.v] = dist[e.u] + e.weight;
                }
            }
        }

        // Negative Cycle Check
        for (EDGE e : edges) {

            // TODO 2: One extra relaxation pass
            if (dist[e.u] != Integer.MAX_VALUE &&
                dist[e.u] + e.weight < dist[e.v]) {

                throw new RuntimeException(
                    "Reachable Negative Cycle Detected!"
                );
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        List<EDGE> edges = new ArrayList<>();

        edges.add(new EDGE(0,1,6));
        edges.add(new EDGE(0,2,5));
        edges.add(new EDGE(1,3,8));
        edges.add(new EDGE(2,1,-2));

        int[] result = bellmanFord(4, edges, 0);

        System.out.println("Shortest Distances:");

        for(int d : result)
            System.out.print(d + " ");
    }
}
