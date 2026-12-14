public class ListLagu {
    private Lagu first;

    public void createList() {
        first = null;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public void insertFirst(Lagu L) {
        L.next = first;
        first = L;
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
        Lagu p = first;
        while (p.next.next != null) p = p.next;
        p.next = null;
    }

    public void deleteAfter(Lagu prec) {
        if (prec != null && prec.next != null) prec.next = prec.next.next;
    }

    public Lagu findElm(int id) {
        Lagu p = first;
        while (p != null) {
            if (p.id == id) return p;
            p = p.next;
        }
        return null;
    }

    public void printInfo() {
        if (isEmpty()) {
            System.out.println("Belum ada lagu.");
            return;
        }
        System.out.printf("%-5s %-25s %-18s %-10s %s%n", "ID", "Judul", "Penyanyi", "Genre", "Durasi");
        for (Lagu p = first; p != null; p = p.next) {
            System.out.printf("%-5d %-25s %-18s %-10s %s%n", p.id, p.judul, p.penyanyi, p.genre, SistemPlaylist.formatDurasi(p.durasi));
        }
    }

    public Lagu getFirst() {
        return first;
    }
}
