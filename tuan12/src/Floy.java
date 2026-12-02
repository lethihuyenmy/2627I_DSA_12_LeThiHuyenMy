class GFG {
    static final int INF = (int) 1e8;

    static void floydWarshall(int[][] dist) {
        int V = dist.length;
        int[][] next = new int[V][V];

        // 1. Khoi tao ma tran vet next[][] dua tren ma tran dist[][] ban dau
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i == j) {
                    next[i][j] = i;
                } else if (dist[i][j] != INF) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // 2. Chay thuat toan Floyd-Warshall va cap nhat vet
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                            next[i][j] = next[i][k]; // Luu vet dinh ke tiep
                        }
                    }
                }
            }
        }

        // 3. In ra khoang cach va duong di giua cac cap dinh (danh so tu 1)
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i == j) continue;
                System.out.print("Tu " + (i + 1) + " den " + (j + 1) + ": ");
                if (next[i][j] == -1) {
                    System.out.println("Khong co duong di");
                } else {
                    System.out.print("Chi phi = " + dist[i][j] + " | Duong di: ");
                    printPath(i, j, next);
                    System.out.println();
                }
            }
        }
    }

    // Ham in duong di tu u den v
    static void printPath(int u, int v, int[][] next) {
        if (next[u][v] == -1) return;
        int curr = u;
        System.out.print(curr + 1);
        while (curr != v) {
            curr = next[curr][v];
            System.out.print("->" + (curr + 1));
        }
    }

    public static void main(String[] args) {
        // Test thu voi ma tran dau vao chuan cua GFG (khong co canh = INF)
        int[][] dist = {
                { 0,   4,   2,   INF, INF, INF },
                { 4,   0,   1,   5,   INF, INF },
                { 2,   1,   0,   8,   10,  INF },
                { INF, 5,   8,   0,   2,   6   },
                { INF, INF, 10,  2,   0,   3   },
                { INF, INF, INF, 6,   3,   0   }
        };

        floydWarshall(dist);
    }
}