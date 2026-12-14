public class Lagu {
    public int id;
    public String judul;
    public String penyanyi;
    public String genre;
    public int durasi; // detik
    public Lagu next;

    public Lagu(int id, String judul, String penyanyi, String genre, int durasi) {
        this.id = id;
        this.judul = judul;
        this.penyanyi = penyanyi;
        this.genre = genre;
        this.durasi = durasi;
        this.next = null;
    }
}
