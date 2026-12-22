import java.util.Scanner;

public class RentalKendaraan {

    static String[] namaKendaraan = new String[5];
    static String[] jenis = new String[5];
    static String[] info = new String[5];
    static int[] harga = new int[5];
    static int[] unit = new int[5];
    static String[] kondisi = new String[5];

    static int berhasil = 0;
    static int gagal = 0;
    static int pendapatan = 0;

    public static void main(String[] args) {
        Scanner kendaraan = new Scanner(System.in);

        namaKendaraan[0] = "Toyota Avanza";
        jenis[0] = "Mobil";
        info[0] = "7 Kursi";
        harga[0] = 350000;
        unit[0] = 3;
        kondisi[0] = "Baik";

        namaKendaraan[1] = "Honda Brio";
        jenis[1] = "Mobil";
        info[1] = "5 Kursi";
        harga[1] = 300000;
        unit[1] = 0;
        kondisi[1] = "Baik";

        namaKendaraan[2] = "Honda Beat";
        jenis[2] = "Motor";
        info[2] = "Matic";
        harga[2] = 80000;
        unit[2] = 5;
        kondisi[2] = "Baik";

        namaKendaraan[3] = "Yamaha R15";
        jenis[3] = "Motor";
        info[3] = "Sport";
        harga[3] = 150000;
        unit[3] = 2;
        kondisi[3] = "Rusak";

        namaKendaraan[4] = "Kawasaki Ninja";
        jenis[4] = "Motor";
        info[4] = "Sport";
        harga[4] = 200000;
        unit[4] = 2;
        kondisi[4] = "Baik";

        String namaPetugas;
        System.out.print("Nama Petugas: ");
        namaPetugas = kendaraan.nextLine();

        int pilihan;
        do {
            System.out.println("\n=== RENTAL KENDARAAN ===");
            System.out.println("Petugas: " + namaPetugas);
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa Kendaraan");
            System.out.println("3. Rekap Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            pilihan = kendaraan.nextInt();
            switch (pilihan) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    sewaKendaraan(kendaraan);
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai");
                    break;

                default:
                    System.out.println("Pilihan Tidak Tersedia");
            }
        } while (pilihan != 0);
    }

    static void tampilkanDaftar() {
        System.out.println("\n=== DAFTAR KENDARAAN ===");

        System.out.printf("%-4s %-18s %-10s %-10s %-10s %-6s %-10s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");

        for (int i = 0; i < 5; i++) {
            System.out.printf("%-4d %-18s %-10s %-10s %-10d %-6d %-10s%n",
                    (i + 1), namaKendaraan[i], jenis[i], info[i],
                    harga[i], unit[i], kondisi[i]);
        }
    }

    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;

        if (hari >= 5) {
            total = total - (total * 10 / 100);
        }

        return total;
    }

    static int hitungBiaya(int harga, int hari, int tambahan) {
        int total = (harga + tambahan) * hari;

        if (hari >= 5) {
            total = total - (total * 10 / 100);
        }

        return total;
    }

    static String cekSyarat(int indeks, int hari) {

        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        } else if (!kondisi[indeks].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        } else if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }

        return "OK";
    }

    static void sewaKendaraan(Scanner rental) {
        System.out.print("Nama pelanggan: ");
        String pelanggan = rental.next();

        System.out.print("Nomor kendaraan: ");
        int nomor = rental.nextInt();

        System.out.print("Lama sewa (hari): ");
        int hari = rental.nextInt();

        if (nomor < 1 || nomor > 5) {
            System.out.println("Nomor kendaraan tidak valid");
            gagal++;
            return;
        }

        int indeks = nomor - 1;

        String hasil = cekSyarat(indeks, hari);

        System.out.println("\nPelanggan : " + pelanggan);
        System.out.println("Kendaraan : " + namaKendaraan[indeks]);

        if (hasil.equals("OK")) {
            int tambahan = 0;

            if (jenis[indeks].equals("Mobil") && info[indeks].equals("7 Kursi")) {
                tambahan = 50000;
            } else if (jenis[indeks].equals("Motor") && info[indeks].equals("Sport")) {
                tambahan = 25000;
            }

            int total;

            if (tambahan > 0) {
                total = hitungBiaya(harga[indeks], hari, tambahan);
            } else {
                total = hitungBiaya(harga[indeks], hari);
            }

            unit[indeks]--;
            berhasil++;
            pendapatan += total;

            System.out.println("Status    : BERHASIL");
            System.out.println("Total     : Rp" + total);
            System.out.println("Sisa unit : " + unit[indeks]);

        } else {
            gagal++;
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : " + hasil);
        }
    }

    static void tampilkanRekap() {
        System.out.println("\n=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil : " + berhasil);
        System.out.println("Transaksi gagal    : " + gagal);
        System.out.println("Total pendapatan   : Rp" + pendapatan);
    }
}