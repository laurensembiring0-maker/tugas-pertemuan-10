import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class GuildSystem {
    public static void main(String[] args) {
        String fileName = "guild_data.dat";

        // =========================================================================
        // SKENARIO 1: PROSES SAVE (SERIALIZATION)
        // =========================================================================
        ArrayList<Member> listMemberBaru = new ArrayList<>();
        // NAMA SUDAH DIUPDATE MENJADI LOUERN BRAHMANA
        listMemberBaru.add(new Member("G-001", "Louern Brahmana"));
        listMemberBaru.add(new Member("G-002", "Shadow Master"));
        listMemberBaru.add(new Member("G-003", "Healer Senior"));

        System.out.println("=== Memulai Proses Save Data Guild ===");
        
        try (FileOutputStream fos = new FileOutputStream(fileName);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(listMemberBaru);
            System.out.println("Berhasil! Data Guild telah disimpan ke " + fileName);

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan data: " + e.getMessage());
        }

        System.out.println("\n--------------------------------------------------\n");

        // =========================================================================
        // SKENARIO 2: PROSES LOAD (DESERIALIZATION)
        // =========================================================================
        System.out.println("=== Memulai Proses Load Data Guild ===");

        try (FileInputStream fis = new FileInputStream(fileName);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            // /////////////////////////////////////////////////////////////////////
            // KOMENTAR SYARAT MUTLAK:
            // Melakukan DOWNCASTING dari hasil ois.readObject() yang bertipe Object
            // menjadi tipe spesifiknya kembali, yaitu ArrayList<Member>.
            // Tambahkan '@SuppressWarnings("unchecked")' untuk menghilangkan warning compiler.
            // /////////////////////////////////////////////////////////////////////
            @SuppressWarnings("unchecked")
            ArrayList<Member> listMemberLoad = (ArrayList<Member>) ois.readObject();

            System.out.println("Berhasil me-load data dari harddisk!\n");
            System.out.println("Daftar Member Guild Saat Ini:");
            System.out.println("=====================================");
            
            for (Member m : listMemberLoad) {
                System.out.println("ID   : " + m.getId());
                System.out.println("Nama : " + m.getNama());
                System.out.println("-------------------------------------");
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Terjadi kesalahan saat membaca data: " + e.getMessage());
        }
    }
}