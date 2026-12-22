import java.util.Scanner;

public class quizpemro22dec {
    static String[] nama = {"Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"};
    static String[] jenis = {"Mobil", "Mobil", "Motor", "Motor", "Motor"};
    static String[] info = {"7 kursi", "5 kursi", "Matic", "Sport", "Sport"};
    static long[] harga = {350000, 300000, 80000, 150000, 200000};
    static int[] unit = {3, 0, 5, 2, 2};
    static String[] kondisi = {"Baik", "Baik", "Baik", "Rusak", "Baik"};

    static int berhasil = 0;
    static int gagal = 0;
    static long totalPendapatan = 0;

    public static void main(String[] args) {
        Scanner rin = new Scanner(System.in);

        System.out.print("Nama petugas: ");
        String petugas = rin.nextLine();

        int menu = -1;
        while (menu != 0) {
            System.out.println("\n=== RENTAL KENDARAAN (Petugas: \"" + petugas + "\") ===");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            menu = rin.nextInt();
            rin.nextLine();

            switch (menu) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    System.out.print("Nama pelanggan: ");
                    String pelanggan = rin.nextLine();
                    System.out.print("Nomor kendaraan: ");
                    int nomor = rin.nextInt();
                    System.out.print("Lama sewa (hari): ");
                    int hari = rin.nextInt();
                    rin.nextLine();

                    int idx = nomor - 1;
                    String hasilCek = cekSyarat(idx, hari);

                    System.out.println("------------------------------");
                    System.out.println("Pelanggan : " + pelanggan);
                    if (!hasilCek.equals("OK")) {
                        System.out.println("Status    : GAGAL");
                        System.out.println("Alasan    : " + hasilCek);
                        gagal++;
                    } else {
                        long bayar;
                        if (jenis[idx].equals("Mobil") && info[idx].equals("7 kursi")) {
                            bayar = hitungBiaya(harga[idx], hari, 50000);
                        } else if (jenis[idx].equals("Motor") && info[idx].equals("Sport")) {
                            bayar = hitungBiaya(harga[idx], hari, 25000);
                        } else {
                            bayar = hitungBiaya(harga[idx], hari);
                        }

                        unit[idx]--;
                        berhasil++;
                        totalPendapatan += bayar;

                        System.out.println("Kendaraan : " + nama[idx] + " (" + jenis[idx] + ", " + info[idx] + ")");
                        System.out.println("Status    : BERHASIL");
                        System.out.println("Total     : Rp" + bayar);
                        System.out.println("Sisa unit : " + unit[idx]);
                    }
                    System.out.println("------------------------------");
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak ada.");
            }
        }
        rin.close();
    }

    static void tampilkanDaftar() {
        System.out.printf("%-3s %-15s %-7s %-8s %-8s %-5s %-7s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-3d %-15s %-7s %-8s %-8d %-5d %-7s%n",
                    i + 1, nama[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }

    static long hitungBiaya(long hargaHari, int hari) {
        long total = hargaHari * hari;
        if (hari >= 5) {
            total = total - (total * 10 / 100);
        }
        return total;
    }

    static long hitungBiaya(long hargaHari, int hari, long tambahan) {
        long total = (hargaHari + tambahan) * hari;
        if (hari >= 5) {
            total = total - (total * 10 / 100);
        }
        return total;
    }

    static String cekSyarat(int idx, int hari) {
        if (idx < 0 || idx >= nama.length) {
            return "Nomor kendaraan tidak valid";
        }
        if (unit[idx] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisi[idx].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil : " + berhasil + " Transaksi");
        System.out.println("Gagal              : " + gagal);
        System.out.println("Total pendapatan   : Rp" + totalPendapatan);
    }
}