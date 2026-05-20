package tugas5;

public abstract class Member {
    protected String namaLengkap;
    protected String alamat;
    protected String email;
    protected String namaAnggota;
    protected String prodi;
    protected String divisi;
    
    public abstract void tambahData();
    
    public abstract String password();
}
