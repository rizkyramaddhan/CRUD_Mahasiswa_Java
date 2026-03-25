package service;

import model.Mahasiswa;
import java.util.ArrayList;

public class MahasiswaService {
    private ArrayList<Mahasiswa> list = new ArrayList<>();

    // Create
    public void tambah(Mahasiswa mhs){
        list.add(mhs);
    }

    // Read
    public ArrayList<Mahasiswa> getAll(){
        return list;
    }

    public void update(int index, Mahasiswa mhs){
        list.set(index, mhs);
    }

    public void delete(int index){
        list.remove(index);
    }

}
