// Enum untuk dimensi (sederhana, hanya untuk menunjukkan atribut)
enum Dimensi {
    Bidang, Ruang
}

// Kelas parent abstrak
abstract class Bentuk {
    protected Dimensi dimensi;
    protected String nama;

    public Bentuk(Dimensi dimensi, String nama) {
        this.dimensi = dimensi;
        this.nama = nama;
    }

    // Method abstrak untuk menghitung luas (tanpa parameter)
    public abstract double HitungLuas();
}

// Kelas turunan: Lingkaran
class Lingkaran extends Bentuk {
    private double jariJari;

    public Lingkaran(double jariJari) {
        super(Dimensi.Bidang, "Lingkaran");
        this.jariJari = jariJari;
    }

    @Override
    public double HitungLuas() {
        return 3.14 * jariJari * jariJari; // Rumus sederhana (menggunakan 3.14 untuk pi)
    }
}

// Kelas turunan: Segitiga
class Segitiga extends Bentuk {
    private double alas;
    private double tinggi;

    public Segitiga(double alas, double tinggi) {
        super(Dimensi.Bidang, "Segitiga");
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double HitungLuas() {
        return (alas * tinggi) / 2;
    }
}

// Kelas turunan: Trapesium
class Trapesium extends Bentuk {
    private double sisiAtas;
    private double sisiBawah;
    private double tinggi;

    public Trapesium(double sisiAtas, double sisiBawah, double tinggi) {
        super(Dimensi.Bidang, "Trapesium");
        this.sisiAtas = sisiAtas;
        this.sisiBawah = sisiBawah;
        this.tinggi = tinggi;
    }

    @Override
    public double HitungLuas() {
        return ((sisiAtas + sisiBawah) / 2) * tinggi;
    }
}

// Kelas turunan: Kerucut (disederhanakan, hanya luas alas)
class Kerucut extends Bentuk {
    private double jariJari;
    private double tinggi;

    public Kerucut(double jariJari, double tinggi) {
        super(Dimensi.Ruang, "Kerucut");
        this.jariJari = jariJari;
        this.tinggi = tinggi;
    }

    @Override
    public double HitungLuas() {
        return 3.14 * jariJari * jariJari; // Hanya luas alas untuk sederhana
    }
}

// Kelas turunan: Silinder (disederhanakan, hanya luas alas)
class Silinder extends Bentuk {
    private double jariJari;
    private double tinggi;

    public Silinder(double jariJari, double tinggi) {
        super(Dimensi.Ruang, "Silinder");
        this.jariJari = jariJari;
        this.tinggi = tinggi;
    }

    @Override
    public double HitungLuas() {
        return 2 * 3.14 * jariJari * jariJari; // Hanya 2 luas alas untuk sederhana
    }
}

// Kelas utama untuk demo
public class main {
    public static void main(String[] args) {
        // Buat objek dari setiap bentuk
        Bentuk lingkaran = new Lingkaran(30);
        Bentuk segitiga = new Segitiga(10, 5);
        Bentuk trapesium = new Trapesium(5, 10, 4);
        Bentuk kerucut = new Kerucut(30, 50);
        Bentuk silinder = new Silinder(20, 40);

        // Simpan dalam array untuk demo polimorfisme
        Bentuk[] bentukArray = {lingkaran, segitiga, trapesium, kerucut, silinder};

        // Panggil HitungLuas() untuk setiap objek (hasil berbeda tergantung tipe)
        for (Bentuk b : bentukArray) {
            System.out.println("Nama Bentuk: " + b.nama);
            System.out.println("Dimensi: " + b.dimensi);
            System.out.println("Luas: " + b.HitungLuas());
            System.out.println("-------------------");
        }
    }
}