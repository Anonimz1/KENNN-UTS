class Seafood extends Makanan{
    private String jenis;
    private String rasa;
    public Seafood(String nama, int harga, int stok, String jenis, String rasa){
        super(nama, harga, stok);
        this.jenis = jenis;
        this.rasa = rasa;

    }
    @Override
    public void tampil(){
        System.out.println("Nama : " + getNama());
        System.out.println("Harga : " + getHarga());
        System.out.println("Stok : " + getStok());
        System.out.println("Jenis : "+ jenis);
        System.out.println("Rasa : "+ rasa);
    }
}

