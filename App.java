package Latihan1;

class app {
    public static void main(String[] args) {
        bujurSangkar bs = new bujurSangkar("Bujur Sangkar", 5);
        bs.info();
        bs.luas();
        System.out.println("-------------------------");
        lingkaran lg = new lingkaran("Lingkaran", 6);
        lg.info();
        lg.luas();
    }
}
