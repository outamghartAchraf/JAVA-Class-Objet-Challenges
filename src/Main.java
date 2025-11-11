
void main() {

    // challenge 1
    Student student1 = new Student("achraf", 25, 19);
    student1.displayInfo();

    // challenge 2
    Product p1 = new Product(101, "Laptop", 8500.0);
    p1.displayProduct();

    // challenge 3
    Rectangle r1 = new Rectangle(7, 34);
    r1.display();

    // challenge 4
    BankAccount bank1 = new BankAccount(1, 1000);
    bank1.withdraw(500);
    bank1.deposit(500);
    bank1.displayBalance();

    // challenge 5
    Car car1 = new Car("Toyota", "Corolla", 2022);
    car1.displayCar();

    //challenge 6
    Circle c1 = new Circle(55);
    c1.display();

    //challenge 7
    Movie m1 = new Movie("dixster", 8);
    m1.displayRating();

    // challange 8
   Employee emp1 = new Employee("achraf", 100000);
   emp1.display();

   // challange 9

   Book book1 = new Book("java", "achraf", 100);
   Book book2 = new Book("javascript", "jhon", 150);
   Book book3 = new Book("python", "hamza", 200);

   book1.display();
   book2.display();
   book3.display();

   // challange 10

    Temperature temp1 = new Temperature(15);
    temp1.display();





}
