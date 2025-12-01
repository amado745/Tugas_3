import java.util.*;

class GraphDFS {
    private int V;
    private LinkedList<Integer> adj[];
    private String[] nodeNames;
    // Variabel baru untuk menyimpan urutan kunjungan
    private ArrayList<String> jejakKunjungan = new ArrayList<>();

    GraphDFS(int v) {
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

    void DFSUtil(int v, boolean visited[], String target) {
        visited[v] = true;
        
        // SIMPAN node ke dalam daftar jejak
        jejakKunjungan.add(nodeNames[v]);

        if (nodeNames[v].equals(target)) {
            System.out.println("--> TARGET DITEMUKAN: " + target);
            // Kita tidak langsung exit, agar bisa print jejak di fungsi pemanggil
            return; 
        }

        Iterator<Integer> i = adj[v].listIterator();
        while (i.hasNext()) {
            int n = i.next();
            // Cek kondisi agar tidak lanjut jika target sudah ketemu (opsional untuk optimasi)
            if (!jejakKunjungan.contains(target) && !visited[n]) {
                DFSUtil(n, visited, target);
            }
        }
    }

    void DFS(int startNode, String target) {
        boolean visited[] = new boolean[V];
        jejakKunjungan.clear(); // Bersihkan jejak sebelumnya

        System.out.println("=== Memulai DFS ===");
        DFSUtil(startNode, visited, target);

        // MENAMPILKAN HASIL AKHIR
        System.out.println("\n[Laporan Akhir DFS]");
        System.out.println("Urutan node yang dikunjungi: " + jejakKunjungan);
    }

    public static void main(String args[]) {
        GraphDFS g = new GraphDFS(8);
        g.addEdge(0, 1); g.addEdge(0, 2);
        g.addEdge(1, 3); g.addEdge(1, 4);
        g.addEdge(2, 5); g.addEdge(2, 6);
        g.addEdge(3, 7);

        g.DFS(0, "a5");
    }
}