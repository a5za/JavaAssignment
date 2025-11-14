public class Test2 { public static void main(String[] args) {

        student s1 = new student();
        s1.id = 101;
        s1.name = "Ata";
        s1.totalMarks = 300;
        s1.totalHours = 20;

        student s2 = new student();
        s2.id = 102;
        s2.name = "Essa";
        s2.totalMarks = 600;
        s2.totalHours = 30;

        s1.getAvg();
        s2.getAvg();
    }

}

class student { int id; String name; int totalMarks; int totalHours;

    public double getAvg() {
        double avg = totalMarks / totalHours;
        return avg;
    }

    public void printInf() {
        System.out.print("ID : " + id + "  Name : " + name + "  AVG : " + (totalMarks / totalHours));
    }

}
