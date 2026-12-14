public class NodeBST {
    public int idLagu;
    public int jumlahDiputar;
    public Lagu adrLagu;
    public NodeBST left;
    public NodeBST right;

    public NodeBST(Lagu adrLagu) {
        this.idLagu = adrLagu.id;
        this.jumlahDiputar = 0;
        this.adrLagu = adrLagu;
        this.left = null;
        this.right = null;
    }
}
