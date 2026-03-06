public class ShoppingSystem {

    public static void main(String[] args) {

        Electronics phone = new Electronics(1, "Smartphone", 800, 2, "Samsung");
        phone.displayProductDetails();
        phone.getWarrantyDetails();

        System.out.println();

        Clothing shirt = new Clothing(2, "T-Shirt", 25, "M", "Black");
        shirt.displayProductDetails();
        shirt.checkSizeAvailability();

        System.out.println();

        Book book = new Book(3, "Java Programming", 45, "James Gosling", "123456789");
        book.displayProductDetails();
        book.getAuthorInfo();
    }
}