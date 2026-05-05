import java.util.ArrayList;
class Kasir {
    public int hitungTotal(ArrayList<Transaksi>Table){
        int total = 0;
        for(Transaksi t : Table){
            total += t.getSubTotal();
        }
        return total;
    }
    public double tampilTotal(ArrayList<Transaksi>Table){
        int total = hitungTotal(Table);
        double diskon = total > 100000 ? total * 0.05 : 0; 
        double pajak = total * 0.1;
        double totalbayar = total - diskon + pajak;
        System.out.println("Subtotal : " + total);
        System.out.println("Diskon   : " + diskon);
        System.out.println("Pajak    : " + pajak);
        System.out.println("Total    : " + totalbayar);
        return totalbayar;
    }
    public void bayar(int uang, double totalbayar){
        if(uang >= totalbayar){
            System.out.println("Kembalian : " + (uang - totalbayar));
        }else{
             System.out.println("Uang Tidak Cukup");
        }
    }
}
