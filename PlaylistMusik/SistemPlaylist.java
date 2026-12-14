import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SistemPlaylist {
    private ListPengguna daftarPengguna;
    private ListLagu daftarLagu;
    private BSTKatalog katalog;

    public SistemPlaylist() {
        daftarPengguna = new ListPengguna();
        daftarLagu = new ListLagu();
        katalog = new BSTKatalog();
        daftarPengguna.createList();
        daftarLagu.createList();
        katalog.createTree();
    }

    public static String formatDurasi(int detik) {
        return String.format("%d:%02d", detik / 60, detik % 60);
    }

    // ---------- data dasar ----------

    public boolean tambahPengguna(String username, String nama, String tipeAkun) {
        if (daftarPengguna.findElm(username) != null) return false;
        daftarPengguna.insertLast(new Pengguna(username, nama, tipeAkun));
        return true;
    }

    public boolean tambahLagu(int id, String judul, String penyanyi, String genre, int durasi) {
        if (daftarLagu.findElm(id) != null) return false;
        Lagu l = new Lagu(id, judul, penyanyi, genre, durasi);
        daftarLagu.insertFirst(l);
        katalog.insert(new NodeBST(l));
        return true;
    }

    public ListPengguna getDaftarPengguna() {
        return daftarPengguna;
    }

    public ListLagu getDaftarLagu() {
        return daftarLagu;
    }

    public BSTKatalog getKatalog() {
        return katalog;
    }

    // ---------- playlist ----------

    public void tambahLaguKePlaylist(String username, int idLagu) {
        Pengguna p = daftarPengguna.findElm(username);
        Lagu l = daftarLagu.findElm(idLagu);
        if (p == null) {
            System.out.println("Pengguna tidak ditemukan.");
            return;
        }
        if (l == null) {
            System.out.println("Lagu tidak ditemukan.");
            return;
        }
        if (daftarPengguna.findChild(p, idLagu) != null) {
            System.out.println("Lagu sudah ada di playlist " + p.username + ".");
            return;
        }
        daftarPengguna.insertFirstChild(p, new Relasi(l));
        System.out.println("\"" + l.judul + "\" ditambahkan ke playlist " + p.username + ".");
    }

    public void hapusLaguDariPlaylist(String username, int idLagu) {
        Pengguna p = daftarPengguna.findElm(username);
        if (p == null) {
            System.out.println("Pengguna tidak ditemukan.");
            return;
        }
        Relasi target = daftarPengguna.findChild(p, idLagu);
        if (target == null) {
            System.out.println("Lagu tidak ada di playlist.");
            return;
        }
        if (target == p.firstChild) {
            daftarPengguna.deleteFirstChild(p);
        } else {
            Relasi prec = p.firstChild;
            while (prec.next != target) prec = prec.next;
            if (target.next == null) daftarPengguna.deleteLastChild(p);
            else daftarPengguna.deleteAfterChild(p, prec);
        }
        System.out.println("Lagu dihapus dari playlist " + p.username + ".");
    }

    public void tampilPlaylist(String username) {
        Pengguna p = daftarPengguna.findElm(username);
        if (p == null) {
            System.out.println("Pengguna tidak ditemukan.");
            return;
        }
        System.out.println("Playlist " + p.nama + " (" + p.username + "):");
        daftarPengguna.printChild(p);
    }

    // ---------- fungsi khusus ----------

    // 1. putar lagu -> jumlah diputar bertambah di BST
    public void putarLagu(int idLagu) {
        NodeBST n = katalog.search(idLagu);
        if (n == null) {
            System.out.println("Lagu tidak ada di katalog.");
            return;
        }
        katalog.tambahPutar(idLagu);
        System.out.println("Memutar: " + n.adrLagu.judul + " - " + n.adrLagu.penyanyi
                + " (total diputar " + n.jumlahDiputar + "x)");
    }

    // 2. lagu paling banyak disimpan pengguna
    public void tampilLaguTerbanyakDisimpan() {
        int max = 0;
        for (Lagu l = daftarLagu.getFirst(); l != null; l = l.next) {
            max = Math.max(max, hitungJumlahDisimpan(l.id));
        }
        if (max == 0) {
            System.out.println("Belum ada lagu yang disimpan pengguna.");
            return;
        }
        System.out.println("Lagu paling banyak disimpan (" + max + " pengguna):");
        for (Lagu l = daftarLagu.getFirst(); l != null; l = l.next) {
            if (hitungJumlahDisimpan(l.id) == max) {
                System.out.println("- " + l.judul + " - " + l.penyanyi);
            }
        }
    }

    // 3. rekomendasi: lagu segenre dengan genre terbanyak di playlist, yang belum disimpan
    public void rekomendasi(String username) {
        Pengguna p = daftarPengguna.findElm(username);
        if (p == null) {
            System.out.println("Pengguna tidak ditemukan.");
            return;
        }
        String genre = daftarPengguna.getGenreTerbanyak(p);
        if (genre == null) {
            System.out.println("Playlist masih kosong, belum bisa memberi rekomendasi.");
            return;
        }
        System.out.println("Genre terbanyak di playlist " + p.username + ": " + genre);
        boolean ada = false;
        for (Lagu l = daftarLagu.getFirst(); l != null; l = l.next) {
            if (l.genre.equalsIgnoreCase(genre) && daftarPengguna.findChild(p, l.id) == null) {
                System.out.println("- " + l.judul + " - " + l.penyanyi);
                ada = true;
            }
        }
        if (!ada) System.out.println("Tidak ada lagu baru dengan genre tersebut.");
    }

    // 4. total durasi playlist
    public int totalDurasiPlaylist(String username) {
        Pengguna p = daftarPengguna.findElm(username);
        if (p == null) return -1;
        return daftarPengguna.hitungTotalDurasi(p);
    }

    // ---------- fungsi saran (opsional) ----------

    public void shufflePlaylist(String username) {
        Pengguna p = daftarPengguna.findElm(username);
        if (p == null) {
            System.out.println("Pengguna tidak ditemukan.");
            return;
        }
        List<Lagu> temp = new ArrayList<>();
        for (Relasi r = p.firstChild; r != null; r = r.next) temp.add(r.adrLagu);
        if (temp.isEmpty()) {
            System.out.println("Playlist kosong.");
            return;
        }
        Collections.shuffle(temp);
        System.out.println("Memutar playlist " + p.username + " (acak):");
        int no = 1;
        for (Lagu l : temp) {
            katalog.tambahPutar(l.id);
            System.out.println(no++ + ". " + l.judul + " - " + l.penyanyi);
        }
    }

    public void tampilTrending5() {
        katalog.printTrending(5);
    }

    public void tampilLaguBersama(String user1, String user2) {
        Pengguna a = daftarPengguna.findElm(user1);
        Pengguna b = daftarPengguna.findElm(user2);
        if (a == null || b == null) {
            System.out.println("Salah satu pengguna tidak ditemukan.");
            return;
        }
        System.out.println("Lagu yang disimpan " + a.username + " dan " + b.username + ":");
        boolean ada = false;
        for (Relasi r = a.firstChild; r != null; r = r.next) {
            if (daftarPengguna.findChild(b, r.adrLagu.id) != null) {
                System.out.println("- " + r.adrLagu.judul + " - " + r.adrLagu.penyanyi);
                ada = true;
            }
        }
        if (!ada) System.out.println("(tidak ada lagu yang sama)");
    }

    // ---------- helper ----------

    private int hitungJumlahDisimpan(int idLagu) {
        int jml = 0;
        for (Pengguna p = daftarPengguna.getFirst(); p != null; p = p.next) {
            if (daftarPengguna.findChild(p, idLagu) != null) jml++;
        }
        return jml;
    }
}
