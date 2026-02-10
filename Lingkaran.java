package Latihan1;

class lingkaran extends bidangDuaDimensi {
    private int jariJari;

    public lingkaran(String nama, int jariJari) {
        super(nama);
        this.jariJari = jariJari;
    }
    @Override
    double luas() {
        if (jariJari % 7 == 0) {
            double luas = (22.0 / 7) * jariJari * jariJari;
            System.out.println("Jari-Jari: " + jariJari + "\nLuas: " + "22/7" + " x " + jariJari + " x " + jariJari + " = " + luas);
            return luas;
        } else {
            double luas = 3.14 * jariJari * jariJari;
            System.out.println("Jari-Jari: " + jariJari + "\nLuas: " + "3.14" + " x " + jariJari + " x " + jariJari + " = " + luas);
            return luas;
        }
    }
}
