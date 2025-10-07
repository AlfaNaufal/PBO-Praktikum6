//********************************************************************
//  Commission.java       Author: Naufal Alfa
//
//  Merepresentasikan seorang karyawan yang dibayar perjam
//  dan juga mendapatkan komisi.
//********************************************************************

public class Commission extends Hourly
{
   private double totalSales;
   private double commissionRate;

   //  Mengatur data awal untuk karyawan dengan komisi menggunakan informasi yang diberikan.
   public Commission (String eName, String eAddress, String ePhone,
                      String socSecNumber, double rate, double commissionRate){
      super (eName, eAddress, ePhone, socSecNumber, rate);
      this.commissionRate = commissionRate;
      totalSales = 0;
   }

   //  Menambahkan jumlah penjualan ke total penjualan karyawan ini.
   public void addSales (double sales){
      totalSales += sales;
   }

   //  mengelola jumlah gaji untuk karyawan yang mendapat komisi berdasarkan jam kerja dan total penjualan.
   public double pay(){
      double payment = super.pay() + (commissionRate * totalSales);
      totalSales = 0;
      return payment;
   }

   //  Mengembalikan informasi tentang karyawan berkomisi ini sebagai string.
   public String toString(){
      String result = super.toString();
      result += "\nTotal sales: " + totalSales;
      return result;
   }
}
