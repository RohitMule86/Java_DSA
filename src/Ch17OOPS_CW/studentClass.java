package Ch17OOPS_CW;

public class studentClass {

    //Creating a new data type named as student

    public static void main(String[] args) {
        Student s1 = new Student("Rohit",3052,92.3);
        System.out.println(s1.name);
        System.out.println(s1.rno);
        System.out.println(s1.percent);

        Student s2 = new Student("Rahul",3051,90.3);
        System.out.println(s2.name);
        System.out.println(s2.rno);
        System.out.println(s2.percent);
    }
}
