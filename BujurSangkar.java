package Latihan1;

class bujurSangkar extends bidangDuaDimensi {
    private int sisi;

    //constructor
    public bujurSangkar(String nama, int sisi) {
        super(nama);
        this.sisi = sisi;
    }
    
    @Override
    double luas() {
        double luas = sisi * sisi;
        System.out.println("Sisi: " + sisi + "\nLuas: " + sisi + " x " + sisi + " : " + luas);
        return luas;
    }
}
