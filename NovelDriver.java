public class NovelDriver {
    public static void main(String[] args) {
        //Membuat objek Novel
        Novel novel1 = new Novel(123456, "The Great Gatsby", "F. Scott Fitzgerald", 150000, "Fiction");
        Novel novel2 = new Novel(789012, "To Kill a Mockingbird", "Harper Lee", 180000, "Drama");

        //Menampilkan informasi novel
        System.out.println("Informasi Novel 1:");
        novel1.displayInfo();
        System.out.println();

        System.out.println("Informasi Novel 2:");
        novel2.displayInfo();
        System.out.println();

        //Mengubah harga novel1
        novel1.setprice(160000);
        System.out.println("Setelah mengubah harga Novel 1:");
        novel1.displayInfo();
    }
}
