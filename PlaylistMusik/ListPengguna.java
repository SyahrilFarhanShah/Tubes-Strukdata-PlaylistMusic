public class ListPengguna {
    private Pengguna first;

    public void createList() {
        first = null;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public void insertLast(Pengguna P) {
        if (isEmpty()) {
            first = P;
            return;
        }
        Pengguna q = first;
        while (q.next != null) q = q.next;
        q.next = P;
    }

    public void deleteFirst() {
        if (!isEmpty()) first = first.next;
    }

    public void deleteLast() {
        if (isEmpty()) return;
        if (first.next == null) {
            first = null;
            return;
        }
        Pengguna q = first;
        while (q.next.next != null) q = q.next;
        q.next = null;
    }

    public void deleteAfter(Pengguna prec) {
        if (prec != null && prec.next != null) prec.next = prec.next.next;
    }

    public Pengguna findElm(String username) {
        Pengguna q = first;
        while (q != null) {
            if (q.username.equalsIgnoreCase(username)) return q;
            q = q.next;
        }
        return null;
    }

    public void printInfo() {
        if (isEmpty()) {
            System.out.println("Belum ada pengguna.");
            return;
        }
        System.out.printf("%-15s %-22s %-10s %s%n", "Username", "Nama", "Akun", "Jml Lagu");
        for (Pengguna q = first; q != null; q = q.next) {
            int jml = 0;
            for (Relasi r = q.firstChild; r != null; r = r.next) jml++;
            System.out.printf("%-15s %-22s %-10s %d%n", q.username, q.nama, q.tipeAkun, jml);
        }
    }

    public Pengguna getFirst() {
        return first;
    }

    // ---------- operasi child (sub-list per parent) ----------

    public void insertFirstChild(Pengguna P, Relasi R) {
        if (P == null || R == null) return;
        R.next = P.firstChild;
        P.firstChild = R;
    }

    public void deleteFirstChild(Pengguna P) {
        if (P == null || P.firstChild == null) return;
        P.firstChild = P.firstChild.next;
    }

    public void deleteLastChild(Pengguna P) {
        if (P == null || P.firstChild == null) return;
        if (P.firstChild.next == null) {
            P.firstChild = null;
            return;
        }
        Relasi r = P.firstChild;
        while (r.next.next != null) r = r.next;
        r.next = null;
    }

    public void deleteAfterChild(Pengguna P, Relasi prec) {
        if (P == null || prec == null || prec.next == null) return;
        prec.next = prec.next.next;
    }

    public Relasi findChild(Pengguna P, int idLagu) {
        if (P == null) return null;
        Relasi r = P.firstChild;
        while (r != null) {
            if (r.adrLagu.id == idLagu) return r;
            r = r.next;
        }
        return null;
    }

    public void printChild(Pengguna P) {
        if (P == null) return;
        if (P.firstChild == null) {
            System.out.println("Playlist kosong.");
            return;
        }
        System.out.printf("%-5s %-25s %-18s %-10s %s%n", "ID", "Judul", "Penyanyi", "Genre", "Durasi");
        for (Relasi r = P.firstChild; r != null; r = r.next) {
            Lagu l = r.adrLagu;
            System.out.printf("%-5d %-25s %-18s %-10s %s%n", l.id, l.judul, l.penyanyi, l.genre, SistemPlaylist.formatDurasi(l.durasi));
        }
    }

    // ---------- fungsi khusus ----------

    public int hitungTotalDurasi(Pengguna P) {
        int total = 0;
        if (P == null) return 0;
        for (Relasi r = P.firstChild; r != null; r = r.next) total += r.adrLagu.durasi;
        return total;
    }

    public String getGenreTerbanyak(Pengguna P) {
        if (P == null || P.firstChild == null) return null;
        String terbaik = null;
        int max = 0;
        for (Relasi r = P.firstChild; r != null; r = r.next) {
            int jml = hitungJumlahGenre(P, r.adrLagu.genre);
            if (jml > max) {
                max = jml;
                terbaik = r.adrLagu.genre;
            }
        }
        return terbaik;
    }

    private int hitungJumlahGenre(Pengguna P, String genre) {
        int jml = 0;
        for (Relasi r = P.firstChild; r != null; r = r.next) {
            if (r.adrLagu.genre.equalsIgnoreCase(genre)) jml++;
        }
        return jml;
    }
}
