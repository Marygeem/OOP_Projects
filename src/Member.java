public class Member extends Person {
    Member(String name, int id, int age){
        super(name,id,age);
    }
    void borrowBook(){
        System.out.println("borrowed a book ");
    }
    void returnBook(){
        System.out.println("Returned a book");
    }
    void viewBorrowedBooks(){
        System.out.println("Viewing borrowed books");
    }


}
