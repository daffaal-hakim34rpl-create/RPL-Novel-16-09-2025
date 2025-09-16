public class Main {
    public static void main(String[] args) {
        Novel n1 = new Novel(123456, "Pemula Catur Menjadi GrandMaster", "Daffa Fariz Al-Hakim", "NonFiksi", 85000.0);
        n1.display();

        n1.setPrice(90000.0);
        System.out.println("\nSetelah update harga:");
        System.out.println(n1);
    }
}
