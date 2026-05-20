/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas5;
import java.util.Scanner;

/**
 *
 * @author faika
 */
public class Mahasiswa extends Member {
    protected String nim;
    
    public Mahasiswa(){
        super.namaAnggota = "Mahasiswa";
    }

    @Override
    public void tambahData() {
        Scanner inputData = new Scanner(System.in);
        
        
        System.out.println("Form Tambah Data Mahasiswa");
        System.out.println("========================");
        System.out.print("NIM           : "); this.nim = inputData.nextLine();
        System.out.print("Nama Lengkap   : "); super.namaLengkap = inputData.nextLine();
        System.out.print("Alamat         : "); super.alamat = inputData.nextLine();
        System.out.print("E-Mail         : "); super.email = inputData.nextLine();
        System.out.print("Prodi          : "); super.prodi = inputData.nextLine();

    }

    @Override
    public String password() {
        return nim;
    }
    
    
    
}
