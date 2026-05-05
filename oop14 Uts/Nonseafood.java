class NonSeafood extends Makanan{
    private String jenis;
    private String level;
    public NonSeafood(String nama, int harga, int stok, String jenis, String level){
        super(nama, harga, stok);
        this.jenis = jenis;
        this.level = level;
    }
    @Override
    public void tampil(){
        System.out.println("Nama : " + getNama());
        System.out.println("Harga : " + getHarga());
        System.out.println("Stok : " + getStok());
        System.out.println("Jenis : "+ jenis);
        System.out.println("Level : "+ level);
    }
}

