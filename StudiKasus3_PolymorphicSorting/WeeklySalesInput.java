import java.util.Scanner;

public class WeeklySalesInput{
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan jumlah sales person: ");
        int jumlah = scan.nextInt();
        scan.nextLine(); // consume newline

        Salesperson[] salesStaff = new Salesperson[jumlah];

        System.out.println("\nMasukkan data sales person:");
        for (int i = 0; i < jumlah; i++){
            System.out.println("\nSalesperson ke-" + (i + 1) + ":");
            System.out.print("  Nama Depan  : ");
            String first = scan.nextLine();

            System.out.print("  Nama Belakang: ");
            String last = scan.nextLine();

            System.out.print("  Total Penjualan: ");
            int sales = scan.nextInt();
            scan.nextLine(); // consume newline

            salesStaff[i] = new Salesperson(first, last, sales);
        }

        // Urutkan secara descending menggunakan insertionSort
        Sorting.insertionSort(salesStaff);

        System.out.println("\n=== Ranking Penjualan Mingguan ===\n");
        for (Salesperson s : salesStaff)
            System.out.println(s);

        scan.close();
    }
}
