import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        ArrayList<Makanan> daftar = new ArrayList<Makanan>();
        daftar.add(new Seafood("Udang Bakar", 100000, 10, "Seafood", "pedas"));
        daftar.add(new NonSeafood("Ayam Goreng", 25000, 20, "NonSeafood", "Level 1"));

        ArrayList<Transaksi> Table = new ArrayList<Transaksi>();
        Kasir kasir = new Kasir();
        int pilih;
        do{
            System.out.println("1. Tambah Makanan");
            System.out.println("2. Lihat Makanan");
            System.out.println("3. Beli Makanan");
            System.out.println("4. Tampilkan Transaksi");
            System.out.println("5. Hitung Total");
            System.out.println("6. Bayar");
            System.out.println("7. Keluar");
            System.out.println("Pilih : ");
            pilih = input.nextInt();
            switch(pilih){
                case 1:
                    input.nextLine();
                    System.out.println("1. Nama Makanan : ");
                    String nama = input.nextLine();
                    System.out.println("2. Harga Makanan : ");
                    int harga = input.nextInt();
                    input.nextLine();
                    System.out.println("3. Jumlah Makanan :");
                    int stok = input.nextInt();
                    input.nextLine();
                    System.out.println(("4. Jenis Makanan : "));
                    String jenis = input.nextLine();
                    if(jenis.equalsIgnoreCase("Seafood")){
                        System.out.println("5. Rasa Makanan : ");
                        String rasa = input.nextLine();
                        daftar.add(new Seafood(nama, harga, stok, jenis,rasa));
                    }else{
                        System.out.println("5. Level Makanan : ");
                        String level = input.nextLine();
                        daftar.add(new NonSeafood(nama, harga, stok, jenis, level));
                    }
                    break;
                case 2:
                    for(int i = 0 ; i < daftar.size(); i++){
                        System.out.println("Index : " + i);
                        daftar.get(i).tampil();
                    }
                    break;
                case 3:
                    System.out.println("Masukkan Index : ");
                    int index = input.nextInt();
                    if(index <0 || index > daftar.size()){
                        System.out.println("Index Tidak valid");
                    }else{
                        System.out.println("jumlah : ");
                        int jumlah = input.nextInt();
                        Makanan m = daftar.get(index);
                        if(m.getStok() >= jumlah){
                            m.setStok(m.getStok() - jumlah);
                            Table.add(new Transaksi(m,jumlah));
                        }else{
                            System.out.println("Stok Makanan Tidak cukup");
                        }
                    }
                    break;
                case 4:
                    System.out.println("===Transaksi===");
                    for(Transaksi t : Table){
                        t.tampil();
                    }
                    break;
                case 5:
                    kasir.tampilTotal(Table);
                    break;
                case 6:
                    double totalbayar = kasir.tampilTotal(Table);
                    System.out.println("Masukkan Jumlah Uang : ");
                    int uang = input.nextInt();
                    kasir.bayar(uang,totalbayar);
                    break;
                case 7:
                    System.out.println("Terima Kasih");
                break;
            }
        }while(pilih != 7);
        input.close();
    }
}
