public class Animal {

    //Method: it belongs to class
    //Function: code that performs a specific task and it does not belongs to class
    void eat() {
        System.out.println("Eating methid123");
    }

    void run() {
        System.out.println("Running methid123");
    }

    public static void main(String[] args) {//yes , we can make object of main method
        Animal animal=new Animal();
        animal.run();
        animal.eat();
        Test test=new Test();
        test.test();

    }
}

class Test{
    public void test(){
        System.out.println("test method");
    }
}
