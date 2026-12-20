package Ch17OOPS_CW;

public class Student{
    String name;
    int rno;
    double percent;

    public Student(String Name, int Roll, double Per){ //constructor
        name = Name;
        rno = Roll;
        percent = Per;
    }

    public int getRno(){ //getter: we've just get something but not changed
        return rno;
    }

    public void setRno(int x){ //setter:
        rno = x;
    }
}
