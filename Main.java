public class Main {
    public static void main(String[] args){
        Dog dog = new Dog("Pepsi");
        dog.speak();

        Car car = new Car();
        car.start();

        Teacher teacher = new Teacher("Ahmediyar");
        University university = new University(teacher);
        university.showTeacher();
    }
}
