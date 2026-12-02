// Dijkstra's Algorithm in Java

public class Dijkstra {

    public static void dijkstra(int[][] graph, int source) {
        int count = graph.length;
        boolean[] visitedVertex = new boolean[count];
        int[] distance = new int[count];
        int[] parent = new int[count];
        for (int i = 0; i < count; i++) {
            visitedVertex[i] = false;
            distance[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }

        // Distance of self loop is zero
        distance[source] = 0;
        for (int i = 0; i < count; i++) {

            // Update the distance between neighbouring vertex and source vertex
            int u = findMinDistance(distance, visitedVertex);
            if (u == -1) break;
            visitedVertex[u] = true;

            // Update all the neighbouring vertex distances
            for (int v = 0; v < count; v++) {
                if (!visitedVertex[v] && graph[u][v] != 0 && (distance[u] + graph[u][v] < distance[v])) {
                    distance[v] = distance[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }
        for (int i = 0; i < distance.length; i++) {
            System.out.println(String.format("Distance from %s to %s is %s", source+1, i+1, distance[i]));
            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println("Khong co duong di");
            } else {
                printPath(i,i, parent);
                System.out.println();
            }
        }


    }
    private static void printPath(int currentVertex, int target, int[] parent) {
        if (currentVertex == -1) {
            return;
        }
        printPath(parent[currentVertex], target, parent);
        // Chi in "->" neu chua phai dinh cuoi cung
        if (currentVertex == target) {
            System.out.print(currentVertex + 1);
        } else {
            System.out.print((currentVertex + 1) + "->");
        }
    }

    // Finding the minimum distance
    private static int findMinDistance(int[] distance, boolean[] visitedVertex) {
        int minDistance = Integer.MAX_VALUE;
        int minDistanceVertex = -1;
        for (int i = 0; i < distance.length; i++) {
            if (!visitedVertex[i] && distance[i] < minDistance) {
                minDistance = distance[i];
                minDistanceVertex = i;
            }
        }
        return minDistanceVertex;
    }

    public static void main(String[] args) {
        int graph[][] = new int[][] { { 0, 4, 2, 0, 0, 0 }, { 4, 0, 1, 5, 0, 0 }, { 2, 1, 0, 8, 10, 0 },
                { 0, 5, 8, 0, 2, 6 }, { 0, 0, 10, 2, 0, 3 }, { 0, 0, 0, 6, 3, 0} };
        Dijkstra T = new Dijkstra();
        T.dijkstra(graph, 0);
    }
}