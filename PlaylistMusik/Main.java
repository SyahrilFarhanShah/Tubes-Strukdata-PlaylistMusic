import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);
    static SistemPlaylist sistem = new SistemPlaylist();

    public static void main(String[] args) {
        isiDataAwal();
        int pilih;
        do {
            menu();
            pilih = bacaInt("Pilih menu: ");
            System.out.println();
            jalankan(pilih);
            System.out.println();
        } while (pilih != 0);
        System.out.println("Sampai jumpa!");
    }

    static void menu() {
        String[] barisMenu = {
            "===== PLAYLIST STREAMING MUSIK =====",
            " 1. Tambah pengguna",
            " 2. Tambah lagu ke katalog",
            " 3. Tampilkan semua pengguna",
            " 4. Tampilkan semua lagu",
            " 5. Tambah lagu ke playlist",
            " 6. Hapus lagu dari playlist",
            " 7. Tampilkan playlist pengguna",
            " 8. Putar lagu",
            " 9. Lagu paling banyak disimpan",
            "10. Rekomendasi lagu",
            "11. Total durasi playlist",
            "12. Putar playlist (shuffle)",
            "13. Top 5 trending",
            "14. Lagu yang sama-sama disimpan dua pengguna",
            "15. Tampilkan katalog BST (in-order)",
            "16. Info BST (tinggi, jumlah node, min, max)",
            " 0. Keluar"
        };


        for (String baris : barisMenu) {
            System.out.println(baris);
            try {
                Thread.sleep(1000); 
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    static void jalankan(int pilih) {
        switch (pilih) {
            case 1:
                String u = bacaStr("Username : ");
                String n = bacaStr("Nama     : ");
                String t = bacaStr("Tipe akun (Free/Premium): ");
                System.out.println(sistem.tambahPengguna(u, n, t) ? "Pengguna ditambahkan." : "Username sudah dipakai.");
                break;
            case 2:
                int id = bacaInt("ID lagu : ");
                String judul = bacaStr("Judul   : ");
                String penyanyi = bacaStr("Penyanyi: ");
                String genre = bacaStr("Genre   : ");
                int durasi = bacaInt("Durasi (detik): ");
                System.out.println(sistem.tambahLagu(id, judul, penyanyi, genre, durasi) ? "Lagu ditambahkan." : "ID lagu sudah ada.");
                break;
            case 3:
                sistem.getDaftarPengguna().printInfo();
                break;
            case 4:
                sistem.getDaftarLagu().printInfo();
                break;
            case 5:
                sistem.tambahLaguKePlaylist(bacaStr("Username: "), bacaInt("ID lagu : "));
                break;
            case 6:
                sistem.hapusLaguDariPlaylist(bacaStr("Username: "), bacaInt("ID lagu : "));
                break;
            case 7:
                sistem.tampilPlaylist(bacaStr("Username: "));
                break;
            case 8:
                sistem.putarLagu(bacaInt("ID lagu: "));
                break;
            case 9:
                sistem.tampilLaguTerbanyakDisimpan();
                break;
            case 10:
                sistem.rekomendasi(bacaStr("Username: "));
                break;
            case 11:
                String un = bacaStr("Username: ");
                int total = sistem.totalDurasiPlaylist(un);
                if (total < 0) System.out.println("Pengguna tidak ditemukan.");
                else System.out.println("Total durasi playlist " + un + ": " + SistemPlaylist.formatDurasi(total));
                break;
            case 12:
                sistem.shufflePlaylist(bacaStr("Username: "));
                break;
            case 13:
                sistem.tampilTrending5();
                break;
            case 14:
                sistem.tampilLaguBersama(bacaStr("Username 1: "), bacaStr("Username 2: "));
                break;
            case 15:
                sistem.getKatalog().inOrder();
                break;
            case 16:
                BSTKatalog k = sistem.getKatalog();
                System.out.println("Tinggi     : " + k.height());
                System.out.println("Jumlah node: " + k.countNode());
                if (k.findMin() != null) {
                    System.out.println("ID terkecil: " + k.findMin().idLagu);
                    System.out.println("ID terbesar: " + k.findMax().idLagu);
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Menu tidak tersedia.");
        }
    }

    static void isiDataAwal() {
        sistem.tambahLagu(50, "Hati-Hati di Jalan", "Tulus", "Pop", 246);
        sistem.tambahLagu(30, "Sial", "Mahalini", "Pop", 237);
        sistem.tambahLagu(70, "Bohemian Rhapsody", "Queen", "Rock", 355);
        sistem.tambahLagu(20, "Sempurna", "Andra and The Backbone", "Rock", 281);
        sistem.tambahLagu(40, "Lathi", "Weird Genius", "EDM", 253);
        sistem.tambahLagu(60, "Komang", "Raim Laode", "Pop", 275);
        sistem.tambahLagu(80, "Lose Yourself", "Eminem", "Hip-Hop", 326);

        sistem.tambahPengguna("rina", "Rina Amelia", "Premium");
        sistem.tambahPengguna("budi", "Budi Santoso", "Free");
        sistem.tambahPengguna("sari", "Sari Wulandari", "Premium");

        sistem.tambahLaguKePlaylist("rina", 50);
        sistem.tambahLaguKePlaylist("rina", 30);
        sistem.tambahLaguKePlaylist("rina", 70);
        sistem.tambahLaguKePlaylist("budi", 50);
        sistem.tambahLaguKePlaylist("budi", 20);
        sistem.tambahLaguKePlaylist("sari", 50);
        sistem.tambahLaguKePlaylist("sari", 40);
        sistem.tambahLaguKePlaylist("sari", 30);
        System.out.println();
    }

    static String bacaStr(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka.");
            }
        }
    }
}
