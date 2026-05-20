package tugas5;

public class Show {
    
    public void tampilData(Member member){
        System.out.println("---------------------------------------------------------");
        System.out.println(member.namaLengkap + " Telah Terdaftar Sebagai " + member.namaAnggota + 
                           ", passwordnya adalah : " + member.password());
        System.out.println("Email telah terkirim ke alamat : " + member.email);
        System.out.println("---------------------------------------------------------");
    }
    
    
}
