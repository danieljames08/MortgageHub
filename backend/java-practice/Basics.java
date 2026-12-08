public class Basics {
    public static void main(String[] args) {
        System.out.println(7 / 2);                  //3
        System.out.println(0.1 + 0.2);              //0.30000000000004
        System.out.println(Integer.MAX_VALUE + 1);  //-1
        System.out.println('a' + 1);                //error type casting
        String a = "hi", b = new String("hi");      //
        System.out.println(a == b);                 //false --> references two diff addressess pointers
        System.out.println(a.equals(b));            //true  --> compares contents
        System.out.println((0.1 + 0.2 == 0.3));
    }
}