import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Pemain> timA = new ArrayList<>();
        ArrayList<Pemain> timB = new ArrayList<>();

        isiTimA(timA);
        isiTimB(timB);

        System.out.println("TIM A");
        tampilkan(timA);

        System.out.println("\nTIM B");
        tampilkan(timB);

        System.out.println("\nTim A tinggi ascending");
        urutTinggiAsc(timA);

        System.out.println("\nTim A tinggi descending");
        urutTinggiDesc(timA);

        System.out.println("\nTim A berat ascending");
        urutBeratAsc(timA);

        System.out.println("\nTim A berat descending");
        urutBeratDesc(timA);

        System.out.println("\nTim B tinggi ascending");
        urutTinggiAsc(timB);

        System.out.println("\nTim B tinggi descending");
        urutTinggiDesc(timB);

        System.out.println("\nTim B berat ascending");
        urutBeratAsc(timB);

        System.out.println("\nTim B berat descending");
        urutBeratDesc(timB);

        System.out.println("\nMaksimum dan minimum Tim A");
        cariMaxMin(timA);

        System.out.println("\nMaksimum dan minimum Tim B");
        cariMaxMin(timB);

        ArrayList<Pemain> timC = new ArrayList<>(timB);

        System.out.println("\nTim C hasil copy dari Tim B");
        tampilkan(timC);

        ArrayList<Integer> tinggiA = ambilTinggi(timA);
        ArrayList<Integer> tinggiB = ambilTinggi(timB);
        ArrayList<Integer> beratA = ambilBerat(timA);
        ArrayList<Integer> beratB = ambilBerat(timB);

        Collections.sort(tinggiA);
        Collections.sort(tinggiB);
        Collections.sort(beratA);
        Collections.sort(beratB);

        System.out.println("\nJumlah pemain Tim B dengan tinggi 168 cm: " + hitungBinary(tinggiB, 168));
        System.out.println("Jumlah pemain Tim B dengan tinggi 160 cm: " + hitungBinary(tinggiB, 160));

        System.out.println("\nJumlah pemain Tim A dengan berat 56 kg: " + hitungBinary(beratA, 56));
        System.out.println("Jumlah pemain Tim A dengan berat 53 kg: " + hitungBinary(beratA, 53));

        System.out.println("\nAda tinggi badan yang sama antara Tim A dan Tim B: " + cekKesamaan(tinggiA, tinggiB));
        System.out.println("Ada berat badan yang sama antara Tim A dan Tim B: " + cekKesamaan(beratA, beratB));
    }

    static void isiTimA(ArrayList<Pemain> tim) {
        tim.add(new Pemain(168, 50));
        tim.add(new Pemain(170, 60));
        tim.add(new Pemain(165, 56));
        tim.add(new Pemain(168, 55));
        tim.add(new Pemain(172, 60));
        tim.add(new Pemain(170, 70));
        tim.add(new Pemain(169, 66));
        tim.add(new Pemain(165, 56));
        tim.add(new Pemain(171, 72));
        tim.add(new Pemain(166, 56));
    }

    static void isiTimB(ArrayList<Pemain> tim) {
        tim.add(new Pemain(170, 66));
        tim.add(new Pemain(167, 60));
        tim.add(new Pemain(165, 59));
        tim.add(new Pemain(166, 58));
        tim.add(new Pemain(168, 58));
        tim.add(new Pemain(175, 71));
        tim.add(new Pemain(172, 68));
        tim.add(new Pemain(171, 68));
        tim.add(new Pemain(168, 65));
        tim.add(new Pemain(169, 60));
    }

    static void tampilkan(ArrayList<Pemain> tim) {
        for (Pemain p : tim) {
            System.out.println(p);
        }
    }

    static void urutTinggiAsc(ArrayList<Pemain> tim) {
        ArrayList<Pemain> data = new ArrayList<>(tim);
        data.sort(Comparator.comparingInt(p -> p.tinggi));
        tampilkan(data);
    }

    static void urutTinggiDesc(ArrayList<Pemain> tim) {
        ArrayList<Pemain> data = new ArrayList<>(tim);
        data.sort((p1, p2) -> p2.tinggi - p1.tinggi);
        tampilkan(data);
    }

    static void urutBeratAsc(ArrayList<Pemain> tim) {
        ArrayList<Pemain> data = new ArrayList<>(tim);
        data.sort(Comparator.comparingInt(p -> p.berat));
        tampilkan(data);
    }

    static void urutBeratDesc(ArrayList<Pemain> tim) {
        ArrayList<Pemain> data = new ArrayList<>(tim);
        data.sort((p1, p2) -> p2.berat - p1.berat);
        tampilkan(data);
    }

    static void cariMaxMin(ArrayList<Pemain> tim) {
        int maxTinggi = tim.get(0).tinggi;
        int minTinggi = tim.get(0).tinggi;
        int maxBerat = tim.get(0).berat;
        int minBerat = tim.get(0).berat;

        for (Pemain p : tim) {
            if (p.tinggi > maxTinggi) maxTinggi = p.tinggi;
            if (p.tinggi < minTinggi) minTinggi = p.tinggi;
            if (p.berat > maxBerat) maxBerat = p.berat;
            if (p.berat < minBerat) minBerat = p.berat;
        }

        System.out.println("Tinggi maksimum: " + maxTinggi + " cm");
        System.out.println("Tinggi minimum: " + minTinggi + " cm");
        System.out.println("Berat maksimum: " + maxBerat + " kg");
        System.out.println("Berat minimum: " + minBerat + " kg");
    }

    static ArrayList<Integer> ambilTinggi(ArrayList<Pemain> tim) {
        ArrayList<Integer> data = new ArrayList<>();

        for (Pemain p : tim) {
            data.add(p.tinggi);
        }

        return data;
    }

    static ArrayList<Integer> ambilBerat(ArrayList<Pemain> tim) {
        ArrayList<Integer> data = new ArrayList<>();

        for (Pemain p : tim) {
            data.add(p.berat);
        }

        return data;
    }

    static boolean binarySearch(ArrayList<Integer> data, int cari) {
        int kiri = 0;
        int kanan = data.size() - 1;

        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;

            if (data.get(tengah) == cari) {
                return true;
            } else if (data.get(tengah) < cari) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }

        return false;
    }

    static int hitungBinary(ArrayList<Integer> data, int cari) {
        if (!binarySearch(data, cari)) {
            return 0;
        }

        int jumlah = 0;

        for (int angka : data) {
            if (angka == cari) {
                jumlah++;
            }
        }

        return jumlah;
    }

    static boolean cekKesamaan(ArrayList<Integer> data1, ArrayList<Integer> data2) {
        for (int angka : data1) {
            if (binarySearch(data2, angka)) {
                return true;
            }
        }

        return false;
    }
}