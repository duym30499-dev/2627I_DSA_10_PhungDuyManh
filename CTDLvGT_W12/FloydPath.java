import java.util.*;

public class FloydPath {
    static final long INF = Long.MAX_VALUE / 4;
    static long[][] d;
    static int[][] next;

    static void floyd(int n) {
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (d[i][k] < INF && d[k][j] < INF && d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    static List<Integer> getPath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (next[u][v] == -1) return path;
        path.add(u);
        while (u != v) {
            u = next[u][v];
            path.add(u);
        }
        return path;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        d = new long[n + 1][n + 1];
        next = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(d[i], INF);
            Arrays.fill(next[i], -1);
            d[i][i] = 0;
            next[i][i] = i;
        }

        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            long w = sc.nextLong();
            if (w < d[x][y]) {
                d[x][y] = w;
                next[x][y] = y;
            }
        }

        floyd(n);

        int q = sc.nextInt();
        while (q-- > 0) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            if (d[u][v] == INF) {
                System.out.println("Khong co duong di");
            } else {
                System.out.println("Do dai: " + d[u][v]);
                List<Integer> path = getPath(u, v);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < path.size(); i++) {
                    if (i > 0) sb.append(" -> ");
                    sb.append(path.get(i));
                }
                System.out.println("Duong di: " + sb);
            }
        }
    }
}