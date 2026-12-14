public class Pengguna {
    public String username;
    public String nama;
    public String tipeAkun;
    public Pengguna next;
    public Relasi firstChild;

    public Pengguna(String username, String nama, String tipeAkun) {
        this.username = username;
        this.nama = nama;
        this.tipeAkun = tipeAkun;
        this.next = null;
        this.firstChild = null;
    }
}
