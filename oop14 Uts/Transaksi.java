class Transaksi {
    private Makanan makanan;
    private int jumlah;
    public Transaksi(Makanan makanan, int jumlah){
        this.makanan = makanan;
        this.jumlah = jumlah;
    }
    public int getSubTotal(){
        return makanan.getHarga() * jumlah;
    }
    public void tampil(){
        System.out.println("Transaksi");
        System.out.println("Nama  : " + makanan.getNama());
        System.out.println("Harga : " + makanan.getHarga());
        System.out.println("Stok  : " + makanan.getStok());
        System.out.println("jumlah  : " + jumlah);
    }
    
}
