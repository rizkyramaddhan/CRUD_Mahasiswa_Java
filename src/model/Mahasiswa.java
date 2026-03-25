package model;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String jurusan;

    public Mahasiswa(String nim, String nama, String jurusan){
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }


    public void SetNim(String nim){
        this.nim = nim;
    }

    public String GetNim(){
        return nim;
    }

    public void SetNama(String nama){
        this.nama = nama;
    }

    public String GetNama(){
        return nama;
    }

    public void SetJurusan(String jurusan){
        this.jurusan = jurusan;
    }

    public String GetJurusan(){
        return jurusan;
    }
}
