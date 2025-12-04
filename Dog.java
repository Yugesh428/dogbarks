class Dog {
    String name;
    String breed;
    int size;

    public void bark() {
        System.out.println("Bhau Bhau");
    }
}

public class Tommy {
    public static void main(String[] args) {

        Dog d1 = new Dog();
        d1.size = 40;
        d1.breed = "Husky";
        d1.name = "Tommy";
        d1.bark();

        Dog d2 = new Dog();
        d2.size = 30;
        d2.breed = "German Shepherd";
        d2.name = "Rocky";
        d2.bark();
    }
}
