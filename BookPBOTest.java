public class BookPBOTest {
    public static void main(String[] args) {

        BookPBO book1 = new BookPBO("Panduan Membuat Website", 2022, 180000.0);

        System.out.println("Data Buku Awal");
        book1.print();

        book1.setTitle("HTML,Javascript, dan CSS Lengkap");
        book1.setYear(2025);
        book1.setPrice(300000.0);

        System.out.println("Data Buku Setelah Diubah");
        book1.print();

        System.out.println("Data Buku Dengan Getter");
        System.out.println("Judul Buku  : " + book1.getTitle());
        System.out.println("Tahun Terbit: " + book1.getYear());
        System.out.println("Harga Buku  : Rp" + book1.getPrice());
    }
}
