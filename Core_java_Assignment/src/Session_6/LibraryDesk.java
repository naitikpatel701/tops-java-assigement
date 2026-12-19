package Session_6;

public class LibraryDesk {

    public static void main(String[] args) {

        // 1. Create 6 Book Objects

        Book[] books = new Book[6];

        books[0] = new Book();
        books[0].bookId = 101;
        books[0].title = "Java Basics";
        books[0].author = "Rahul";
        books[0].price = 250;
        books[0].copiesAvailable = 5;

        books[1] = new Book();
        books[1].bookId = 102;
        books[1].title = "Python World";
        books[1].author = "Amit";
        books[1].price = 300;
        books[1].copiesAvailable = 3;

        books[2] = new Book();
        books[2].bookId = 103;
        books[2].title = "Web Development";
        books[2].author = "Jay";
        books[2].price = 200;
        books[2].copiesAvailable = 1;

        books[3] = new Book();
        books[3].bookId = 104;
        books[3].title = "Learn SQL";
        books[3].author = "Raj";
        books[3].price = 400;
        books[3].copiesAvailable = 4;

        books[4] = new Book();
        books[4].bookId = 105;
        books[4].title = "HTML CSS";
        books[4].author = "Karan";
        books[4].price = 150;
        books[4].copiesAvailable = 2;

        books[5] = new Book();
        books[5].bookId = 106;
        books[5].title = "Spring Boot";
        books[5].author = "Nikhil";
        books[5].price = 500;
        books[5].copiesAvailable = 1;


        // 2. Print All Books and Calculate Total Value

        double totalValue = 0;

        System.out.println("===== LIBRARY BOOKS =====");

        for (int i = 0; i < books.length; i++) {

            System.out.println("Book ID: " + books[i].bookId);
            System.out.println("Title: " + books[i].title);
            System.out.println("Author: " + books[i].author);
            System.out.println("Price: " + books[i].price);
            System.out.println("Copies: " + books[i].copiesAvailable);

            totalValue = totalValue +
                    (books[i].price * books[i].copiesAvailable);

            System.out.println("----------------------");
        }

        System.out.println("Total Shelf Value: " + totalValue);


        // 3. Create Member

        Member m1 = new Member();

        m1.memberId = 201;
        m1.memberName = "Meena Trivedi";
        m1.city = "Ahmedabad";
        m1.booksIssued = 0;


        // Find Book Having Maximum Copies

        int max = 0;

        for (int i = 0; i < books.length; i++) {

            if (books[i].copiesAvailable >
                    books[max].copiesAvailable) {

                max = i;
            }
        }


        // Before Borrowing

        System.out.println("\n===== BEFORE BORROWING =====");

        System.out.println("Member: " + m1.memberName);
        System.out.println("Books Issued: " + m1.booksIssued);

        System.out.println("Book: " + books[max].title);
        System.out.println("Copies: " + books[max].copiesAvailable);


        // Borrow Book

        books[max].copiesAvailable--;
        m1.booksIssued++;


        // After Borrowing

        System.out.println("\n===== AFTER BORROWING =====");

        System.out.println("Member: " + m1.memberName);
        System.out.println("Books Issued: " + m1.booksIssued);

        System.out.println("Book: " + books[max].title);
        System.out.println("Copies: " + books[max].copiesAvailable);


        // 4. Create Second Member

        Member m2 = new Member();

        m2.memberId = 202;
        m2.memberName = "Arjun Shah";
        m2.city = "Surat";
        m2.booksIssued = 0;

        Member[] members = {m1, m2};


        // Three Borrow Requests

        int[] memberId = {201, 202, 201};
        int[] bookId = {103, 104, 103};


        System.out.println("\n===== BORROW REQUESTS =====");

        for (int i = 0; i < 3; i++) {

            Member selectedMember = null;
            Book selectedBook = null;

            // Find Member

            for (int j = 0; j < members.length; j++) {

                if (members[j].memberId == memberId[i]) {

                    selectedMember = members[j];
                }
            }


            // Find Book

            for (int j = 0; j < books.length; j++) {

                if (books[j].bookId == bookId[i]) {

                    selectedBook = books[j];
                }
            }


            System.out.println("\nRequest " + (i + 1));

            System.out.println("Member: " +
                    selectedMember.memberName);

            System.out.println("Book: " +
                    selectedBook.title);


            // Check Available Copies

            if (selectedBook.copiesAvailable > 0) {

                selectedBook.copiesAvailable--;

                selectedMember.booksIssued++;

                System.out.println("Book Issued Successfully");

                System.out.println("Remaining Copies: " +
                        selectedBook.copiesAvailable);

            } else {

                System.out.println("No copy available");
            }

        }


        // Final Book Details

        System.out.println("\n===== FINAL BOOK STOCK =====");

        for (int i = 0; i < books.length; i++) {

            System.out.println(books[i].title +
                    " - Copies: " + books[i].copiesAvailable);
        }


        // Final Member Details

        System.out.println("\n===== FINAL MEMBERS =====");

        for (int i = 0; i < members.length; i++) {

            System.out.println(members[i].memberName +
                    " - Books Issued: " + members[i].booksIssued);
        }

    }
}