package tugas5;
import java.util.Scanner;

public class Dosen extends Member {
    protected String nidn;

    public Dosen() {
        super.namaAnggota = "Dosen";
    }

    @Override
    public void tambahData() {
        Scanner inputData = new Scanner(System.in);
        
        
        System.out.println("Form Tambah Data Dosen");
        System.out.println("========================");
        System.out.print("NIDN           : "); this.nidn = inputData.nextLine();
        System.out.print("Nama Lengkap   : "); super.namaLengkap = inputData.nextLine();
        System.out.print("Alamat         : "); super.alamat = inputData.nextLine();
        System.out.print("E-Mail         : "); super.email = inputData.nextLine();
    }

    @Override
    public String password() {
        return nidn;
    }
    
  
    
}
