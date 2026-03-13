public class Main {

    public static void main(String[] args) {

        Dog dog1 = new Dog("Snow", "Ted", 2, "Golden Retriever");
        Dog dog2 = new Dog("Fred", "Jerry", 3, "Golden Retriever");

        System.out.println(dog1);

        if (dog1.equals(dog2)) {
            System.out.println("Dogs are equal");
        } else {
            System.out.println("Dogs are not equal");
        }
    }
}