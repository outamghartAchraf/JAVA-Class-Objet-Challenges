public class Student {
    String name;
    int age;
    float grade;

    Student (String name, int age, int grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("age: " + age);
        System.out.println("grade: " + grade);
    }
}
