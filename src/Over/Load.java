package Over;
class CobaHitung {
    
    int hitung(int p, int l) {
        return (p * l); 
    }

    double hitung(double r) {
        return (2 * 3.14 * r);
    }
}

public class Load extends CobaHitung {
    public static void main(String[] args) {
        Load datar = new Load();
        System.out.println("Hitung Persegi Panjang = " + datar.hitung(10, 5));
        System.out.println("Hitung Lingkaran = " + datar.hitung(6));
    }
}
