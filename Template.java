import java.io.*;
import java.util.*;

public class Template {
    static FastReader in = new FastReader();
    static PrintWriter out = new PrintWriter(System.out);

    public static void main(String[] args) {
        int t = in.getInt(); // number of test cases
        while (t-- > 0) {
            solve();
        }
        out.flush();
    }

    static void solve() {
        int n = in.getInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = in.getInt();


        // Example: sort and print sum
        Arrays.sort(arr);
        int sum = 0;
        for (int x : arr) sum += x;
        out.println(sum);
    }

    // Math helpers
    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
    static long lcm(long a, long b) { return a / gcd((int)a, (int)b) * b; }
    static long modPow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) result = (result * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }

    // Sorting utility
    static void sortIntArrayDesc(int[] arr) {
        Integer[] boxed = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Arrays.sort(boxed, Collections.reverseOrder());
        for (int i = 0; i < arr.length; i++) arr[i] = boxed[i];
    }

    // BFS template
    static void bfs(List<Integer>[] graph, int start) {
        boolean[] visited = new boolean[graph.length];
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start] = true;
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int neighbor : graph[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
    }

    // DFS template
    static void dfs(List<Integer>[] graph, int node, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) dfs(graph, neighbor, visited);
        }
    }

    // Binary search
    static int binarySearch(int[] arr, int target) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) l = mid + 1;
            else r = mid - 1;
        }
        return -1;
    }

    // Modular arithmetic
    static long addMod(long a, long b, long mod) { return ((a % mod) + (b % mod)) % mod; }
    static long mulMod(long a, long b, long mod) { return ((a % mod) * (b % mod)) % mod; }

    // Fast input reader
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;
        public FastReader() { br = new BufferedReader(new InputStreamReader(System.in)); }
        String get() {
            while (st == null || !st.hasMoreElements()) {
                try { st = new StringTokenizer(br.readLine()); }
                catch (IOException e) { e.printStackTrace(); }
            }
            return st.nextToken();
        }
        int getInt() { return Integer.parseInt(get()); }
        long nextLong() { return Long.parseLong(get()); }
        double nextDouble() { return Double.parseDouble(get()); }
        String nextLine() {
            String str = "";
            try { str = br.readLine(); } catch (IOException e) { e.printStackTrace(); }
            return str;
        }
    }
}
