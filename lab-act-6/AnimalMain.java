public class AnimalMain {
    public static void main(String[] args) {
        Animal a1 = new Dog("Buddy");
        Animal a2 = new Cat("Kitty");

        a1.makeSound();
        a2.makeSound();

        a1.setName("Max");
        System.out.println("Updated dog name: " + a1.getName());
    }
}
