//15. Create a class Student that stores the details like admin_no, stu_name, course_joined and fees_paid.
// —> Courses are: JAVA, PYTHON.
// —> The total fees for java is 10k and for python is 7.5k.
// —> Provide a constructor to take required details.The default course is JAVA.
// —> Provide the following methods: getTotalFee(), getDue(), getFeePaid(), payment(amount).

class Student {

    int admin_no;
    String stu_name;
    String[] course_joined;
    int fees_paid;

    Student() {
        this.admin_no = 0;
        this.stu_name = "unknown";
        this.course_joined = new String[]{"JAVA"};
        this.fees_paid = 0;
    }

    Student(int admin_no, String stu_name, String[] course_joined, int fees_paid) {
        this.admin_no = admin_no;
        this.stu_name = stu_name;
        this.course_joined = course_joined;
        this.fees_paid = fees_paid;
    }

    public int getTotalFee() {
        int totalFee = 0;
        for (String course : course_joined) {
            if (course.equals("JAVA")) {
                totalFee += 10000;
            } else if (course.equals("PYTHON")) {
                totalFee += 7500;
            }
        }
        return totalFee;
    }

    public int getDue() {
        return getTotalFee() - fees_paid;
    }

    public int getFeePaid() {
        return fees_paid;
    }

    public void payment(int amount) {
        int due = getDue();
        if (amount > due) {
            System.out.println("Given extra money of : " + (amount - due));
            fees_paid += due;
        } else {
            fees_paid += amount;
        }
    }
}

public class Program15 {

    public static void main(String[] args) {
        String[] courses_joined = {"JAVA", "PYTHON"};
        Student s = new Student(101, "Raghava", courses_joined, 1000);
        System.out.println("Student name : " + s.stu_name);
        System.out.println("Total Fee: " + s.getTotalFee());
        System.out.println("Paid: " + s.getFeePaid());
        System.out.println("Due: " + s.getDue());
        s.payment(2000);
        System.out.println("Due after payment: " + s.getDue());
    }
}
