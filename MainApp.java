import model.*;
import service.RentalService;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();

        while (true) {
            System.out.println("\n=== RENTAL PS RAD ===");
            System.out.println("1. Rental PS4");
            System.out.println("2. Rental PS5");
            System.out.println("3. Rental VIP Room");
            System.out.println("4. Lihat Data Rental");
            System.out.println("5. Selesaikan Rental");
            System.out.println("6. Hapus Data");
            System.out.println("7. Update Data");
            System.out.println("8. Keluar");
            System.out.print("Pilih: ");

            int pilih = sc.nextInt();
            sc.nextLine();

            if (pilih >= 1 && pilih <= 3) {

                System.out.print("Nama Penyewa : ");
                String nama = sc.nextLine();

                System.out.print("No HP        : ");
                String noHp = sc.nextLine();

                System.out.print("Alamat       : ");
                String alamat = sc.nextLine();

                UnitRental unit =
                        (pilih == 1) ? new PlayStation("PS4", "PS4", 10000) :
                        (pilih == 2) ? new PlayStation("PS5", "PS5", 15000) :
                                      new Room("VIP", "VIP ROOM", 25000);

                Rental rental = new Rental(
                        unit.getKode(),
                        nama,
                        noHp,
                        alamat,
                        unit.getJenis(),
                        unit.getTarifPerJam()
                );

                service.create(rental);
            }
            else if (pilih == 4) {
                service.read();
            }
            else if (pilih == 5) {
                System.out.print("Kode: ");
                String kode = sc.nextLine();
                System.out.print("Jam: ");
                int jam = sc.nextInt();
                service.update(kode, jam);
            }
            else if (pilih == 6) {
                System.out.print("Kode: ");
                service.delete(sc.nextLine());
            }
            else if (pilih == 7) {
            System.out.print("Masukkan Kode Transaksi: ");
            String kode = sc.nextLine();

            System.out.print("Nama Baru   : ");
            String nama = sc.nextLine();

             System.out.print("No HP Baru  : ");
            String noHp = sc.nextLine();

            System.out.print("Alamat Baru : ");
            String alamat = sc.nextLine();

             service.updateDataPenyewa(kode, nama, noHp, alamat);
}
            else if(pilih == 8){
                System.out.print("Thank You!!");
                break;
            }
        }
    }
}
