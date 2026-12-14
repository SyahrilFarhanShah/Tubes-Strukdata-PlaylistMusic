import java.util.ArrayList;
import java.util.List;

public class BSTKatalog {
    private NodeBST root;

    public void createTree() {
        root = null;
    }

    public void insert(NodeBST N) {
        root = insertRec(root, N);
    }

    public NodeBST search(int id) {
        return searchRec(root, id);
    }

    public void delete(int id) {
        root = deleteRec(root, id);
    }

    public void inOrder() {
        inOrderRec(root);
    }

    public void preOrder() {
        preOrderRec(root);
    }

    public void postOrder() {
        postOrderRec(root);
    }

    public NodeBST findMin() {
        return minRec(root);
    }

    public NodeBST findMax() {
        NodeBST n = root;
        if (n == null) return null;
        while (n.right != null) n = n.right;
        return n;
    }

    public int height() {
        return heightRec(root);
    }

    public int countNode() {
        return countRec(root);
    }

    public NodeBST getRoot() {
        return root;
    }

    // ---------- fungsi khusus ----------

    public void tambahPutar(int id) {
        NodeBST n = search(id);
        if (n != null) n.jumlahDiputar++;
    }

    public void printTrending(int n) {
        List<NodeBST> daftar = new ArrayList<>();
        kumpulkan(root, daftar);
        daftar.sort((a, b) -> b.jumlahDiputar - a.jumlahDiputar);
        if (daftar.isEmpty()) {
            System.out.println("Katalog masih kosong.");
            return;
        }
        System.out.println("Top " + n + " lagu trending:");
        for (int i = 0; i < n && i < daftar.size(); i++) {
            NodeBST x = daftar.get(i);
            System.out.printf("%d. %s - %s (%d kali diputar)%n", i + 1, x.adrLagu.judul, x.adrLagu.penyanyi, x.jumlahDiputar);
        }
    }

    // ---------- helper rekursif ----------

    private NodeBST insertRec(NodeBST node, NodeBST N) {
        if (node == null) return N;
        if (N.idLagu < node.idLagu) node.left = insertRec(node.left, N);
        else if (N.idLagu > node.idLagu) node.right = insertRec(node.right, N);
        return node;
    }

    private NodeBST searchRec(NodeBST node, int id) {
        if (node == null || node.idLagu == id) return node;
        if (id < node.idLagu) return searchRec(node.left, id);
        return searchRec(node.right, id);
    }

    private NodeBST deleteRec(NodeBST node, int id) {
        if (node == null) return null;
        if (id < node.idLagu) {
            node.left = deleteRec(node.left, id);
        } else if (id > node.idLagu) {
            node.right = deleteRec(node.right, id);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            NodeBST pengganti = minRec(node.right);
            node.idLagu = pengganti.idLagu;
            node.jumlahDiputar = pengganti.jumlahDiputar;
            node.adrLagu = pengganti.adrLagu;
            node.right = deleteRec(node.right, pengganti.idLagu);
        }
        return node;
    }

    private NodeBST minRec(NodeBST node) {
        if (node == null) return null;
        while (node.left != null) node = node.left;
        return node;
    }

    private int heightRec(NodeBST node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    private int countRec(NodeBST node) {
        if (node == null) return 0;
        return 1 + countRec(node.left) + countRec(node.right);
    }

    private void inOrderRec(NodeBST node) {
        if (node == null) return;
        inOrderRec(node.left);
        cetak(node);
        inOrderRec(node.right);
    }

    private void preOrderRec(NodeBST node) {
        if (node == null) return;
        cetak(node);
        preOrderRec(node.left);
        preOrderRec(node.right);
    }

    private void postOrderRec(NodeBST node) {
        if (node == null) return;
        postOrderRec(node.left);
        postOrderRec(node.right);
        cetak(node);
    }

    private void cetak(NodeBST node) {
        System.out.printf("[%d] %s - diputar %dx%n", node.idLagu, node.adrLagu.judul, node.jumlahDiputar);
    }

    private void kumpulkan(NodeBST node, List<NodeBST> hasil) {
        if (node == null) return;
        kumpulkan(node.left, hasil);
        hasil.add(node);
        kumpulkan(node.right, hasil);
    }
}
