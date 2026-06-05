import java.io.Serializable;

// Class harus implements Serializable agar object-nya bisa dikonversi menjadi byte stream
public class Member implements Serializable {
    // serialVersionUID direkomendasikan untuk menjamin kompatibilitas versi object
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nama;

    // Constructor untuk set ID dan Nama
    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter untuk mengambil data saat proses cetak di terminal
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }
}