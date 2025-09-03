//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public void task() {
        System.out.println("Task  Main method");
    }

    public static void main(String[] args) {
        System.out.println("Main Class");
        System.out.println("-----------------------------------------");
//        Animal animal = new Animal();
//        animal.eat();
//        animal.run();
        Main main1=new Main();
        main1.task();
    }
}