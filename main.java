// Kelas Node untuk Binary Search Tree (BST)

import java.security.interfaces.DSAKey;
import java.util.LinkedList;
import java.util.Queue;

class Node {
    Bentuk data;
    Node left;
    Node right;

    public Node(Bentuk data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
// Kelas BinaryTree untuk mengelola Node
class BinaryTree {
    Node root;

    public BinaryTree() {
        this.root = null;
    }

    /**
     * Menyisipkan objek Bentuk ke dalam tree.
     * Aturan: Kiri jika nama objek < nama node, Kanan jika nama objek > nama node.
     */
    public void insert(Bentuk newBentuk) {
        // 1. Kalau tree kosong, Insert objek Bentuk ke dalam Tree
        if (root == null) {
            root = new Node(newBentuk);
            System.out.println("-> Inserted " + newBentuk.nama + " sebagai root.");
            return;
        }

        Node current = root;
        while (true) {
            // Membandingkan nama Bentuk (String.compareTo())
            int comparison = newBentuk.nama.compareTo(current.data.nama);

            if (comparison < 0) {
                // 2. Apabila nama Bentuk secara alphabet datang sebelum nama current node (jelajah kiri)
                
                // 2.a. Apabila node kiri sudah ada, telusuri node tersebut
                if (current.left != null) {
                    current = current.left; // Update current node (loop kembali ke awal)
                } 
                // 2.b. Apabila node kiri tidak ada, Insert
                else {
                    current.left = new Node(newBentuk);
                    System.out.println("-> Inserted " + newBentuk.nama + " di kiri " + current.data.nama + ".");
                    return; // Berhenti eksekusi
                }
            } else if (comparison > 0) {
                // 3. Apabila nama Bentuk secara alphabet datang sesudah nama current node (jelajah kanan)

                // 3.a. Apabila node kanan sudah ada, telusuri node tersebut
                if (current.right != null) {
                    current = current.right; // Update current node (loop kembali ke awal)
                } 
                // 3.b. Apabila node kanan tidak ada, Insert
                else {
                    current.right = new Node(newBentuk);
                    System.out.println("-> Inserted " + newBentuk.nama + " di kanan " + current.data.nama + ".");
                    return; // Berhenti eksekusi
                }
            } else {
                // Jika namanya sama, anggap duplikat dan tidak di-insert.
                System.out.println("-> " + newBentuk.nama + " sudah ada (nama sama), tidak di-insert.");
                return;
            }
        }
    }

    // Fungsi untuk menampilkan isi tree dengan Inorder Traversal (menghasilkan output terurut)
    public void inorderTraversal(Node node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.println("Bentuk: " + node.data.nama + ", Dimensi: " + node.data.dimensi + ", Luas: " + node.data.HitungLuas());
            inorderTraversal(node.right);
        }
    }


//Breadth-first search
public void BFS(){
    if (root == null){
        System.out.println("Tree kosong.");
        return;
    }
    System.out.println("=== Breadth-Firts Search (BFS) ===");
    Queue<Node> queue = new LinkedList<>();
    queue.add(root);
    while (!queue.isEmpty()){
        Node current = queue.poll();
        System.err.println(
            "Nama: " + current.data.nama +
            ", Dimensi: " + current.data.dimensi +
            ", Luas: " + current.data.HitungLuas()
        );
        if (current.left != null){
            queue.add(current.left);
        }
        if (current.right != null){
            queue.add(current.right);
        }
    }
}

//Depth-First Search
public void DFS(Node node){
    if (node == null){
        return;
    }
    System.err.println(
        "Nama: " + node.data.nama +
        ", Dimensi: " + node.data.dimensi +
        ", Luas: " + node.data.HitungLuas()
    );
    DFS(node.left);
    DFS(node.right);
    }
}
// Kelas utama untuk demo
public class main {

    // (Kelas Dimensi, Bentuk, Lingkaran, Segitiga, Trapesium, Kerucut, dan Silinder 
    // ditempatkan di sini atau di file terpisah, sesuai struktur proyek Anda)
    
    public static void main(String[] args) {
        
        // 1. Inisialisasi Binary Tree (mulai dari kosong)
        BinaryTree bst = new BinaryTree();

        // 2. Buat objek Bentuk
        Bentuk lingkaran = new Lingkaran(30);       // L
        Bentuk segitiga = new Segitiga(10, 5);      // S
        Bentuk trapesium = new Trapesium(5, 10, 4); // T
        Bentuk kerucut = new Kerucut(30, 50);       // K
        Bentuk silinder = new Silinder(20, 40);     // S (nama sama dengan Segitiga)

        // 3. Masukkan objek ke dalam Tree (menggunakan fungsi insert BST)
        System.out.println("--- Proses Insertion ke dalam BST ---");
        
        // Urutan insertion:
        bst.insert(trapesium);
        bst.insert(lingkaran);
        bst.insert(segitiga);
        bst.insert(kerucut);
        bst.insert(silinder);

        System.out.println("-------------------------------------");

        // 4. Tampilkan isi tree dengan Inorder Traversal
        // Inorder Traversal akan menampilkan data dalam urutan terurut (alfabetis).
        System.out.println("--- Hasil Inorder Traversal (Urut Alfabetis) ---");
        bst.inorderTraversal(bst.root);
        System.out.println("--------------------------------------------------");

        //BFS
        bst.BFS();
        System.err.println("-----------------------------------------");

        //DFS
        System.err.println("=== Depth-First Search (DFS - Preorder) ===");
        bst.DFS(bst.root);
        System.err.println("-----------------------------------------");
    }
}