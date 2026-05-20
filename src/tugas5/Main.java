package tugas5;
import java.util.Scanner;

public class Main {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        Show show = new Show();

        while (true) {
            System.out.println("==============================");
            System.out.println("SISTEM INFORMASI AKADEMIK");
            System.out.println("==============================");
            System.out.println("1) Tambah Member");
            System.out.println("2) Keluar");
            System.out.print("PILIH MENU [1/2]: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.println("==============================");
                System.out.println("Form Tambah Data Anggota");
                System.out.println("==============================");
                System.out.println("1) Tambah Data Dosen");
                System.out.println("2) Tambah Data Karyawan");
                System.out.println("3) Tambah Data Mahasiswa");
                System.out.print("PILIH MEMBER [1/2/3]: ");
                int subPilihan = input.nextInt();

                Member memberBaru = null;

                switch (subPilihan) {
                    case 1:
                        memberBaru = new Dosen();
                        break;
                    case 2:
                        memberBaru = new Karyawan();
                        break;
                    case 3:
                         memberBaru = new Mahasiswa();
                        break;
                }

                if (memberBaru != null) {
                    memberBaru.tambahData();
                    show.tampilData(memberBaru);
                }

            } else if (pilihan == 2) {
                break;
            }
        }
    }
    
}
