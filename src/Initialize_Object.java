public class Initialize_Object {
    //There are 3 ways to initialize object
//    1st: using refernce variable
//    2nd: using method
//    3rd: using Constructor

    String color;
    int age;

    void initObj(String c, int a) {
        color = c;
        age = a;
    }

    void displayColorAge() {
        System.out.println("color: " + color);
        System.out.println("age: " + age);
    }

    public static void main(String[] args) {


        Initialize_Object initializeObject = new Initialize_Object();
        initializeObject.color = "red";  //  Reference variable
        initializeObject.age = 10;  //  Reference variable
//        System.out.println("Color: " + initializeObject.color);
//        System.out.println("Age: " + initializeObject.age);


        //object initialization Using method
        initializeObject.initObj("Pink", 44);
        initializeObject.displayColorAge();
    }
}
