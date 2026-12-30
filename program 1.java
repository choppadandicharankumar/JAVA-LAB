class Book {
    int id;
    String name;
    double price;

    // Default constructor
    Book() {
        id = 101;
        name = "Java";
        price = 250;
    }

    // Parameterized constructor
    Book(int i, String n, double p) {
        id = i;
        name = n;
        price = p;
    }

    // Overloaded constructor
    Book(int i, String n) {
        id = i;
        name = n;
        price = 300;
    }

    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Book Price: " + price);
        System.out.println();
    }
}

// Driver class
class Main {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book(102, "Python", 400);
        Book b3 = new Book(103, "JavaScript");

        b1.display();
        b2.display();
        b3.display();
    }
}