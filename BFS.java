import java.util.*;

class GraphBFS {
    private int V;
    private LinkedList<Integer> adj[];
    private String[] nodeNames;

    GraphBFS(int v) {
        V = v;
        adj = new LinkedList[v];
        nodeNames = new String[v];
        for (int i = 0; i < v; ++i) {
            adj[i] = new LinkedList();
            nodeNames[i] = "a" + (i + 1);
        }
    }

    void addEdge(int v, int w) {
        adj[v].add(w);
    }

    void BFS(int s, String target) {
        boolean visited[] = new boolean[V];
        LinkedList<Integer> queue = new LinkedList<Integer>();
        
        // List untuk menyimpan laporan urutan pemeriksaan (seperti Log QC di pabrik)
        ArrayList<String> logLaporanQC = new ArrayList<>();

        visited[s] = true;
        queue.add(s);

        System.out.println("=== Memulai BFS (Inspeksi Area) ===");

        boolean found = false;
        while (queue.size() != 0) {
            s = queue.poll();
            
            // CATAT node ke dalam log laporan
            logLaporanQC.add(nodeNames[s]);

            // Cek apakah ini targetnya
            if (nodeNames[s].equals(target)) {
                System.out.println("--> TARGET " + target + " DITEMUKAN di area ini.");
                found = true;
                break; // Berhenti memeriksa jika sudah ketemu
            }

            Iterator<Integer> i = adj[s].listIterator();
            while (i.hasNext()) {
                int n = i.next();
                if (!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }

        // MENAMPILKAN HASIL AKHIR
        System.out.println("\n[Laporan Akhir BFS]");
        System.out.println("Urutan pemeriksaan stasiun: " + logLaporanQC);
    }

    public static void main(String args[]) {
        GraphBFS g = new GraphBFS(8);
        g.addEdge(0, 1); g.addEdge(0, 2);
        g.addEdge(1, 3); g.addEdge(1, 4);
        g.addEdge(2, 5); g.addEdge(2, 6);
        g.addEdge(3, 7);

        g.BFS(0, "a5");
    }
}
