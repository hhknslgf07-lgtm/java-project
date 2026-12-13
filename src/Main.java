
public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Alex", 101, "IT");
        students[1] = new Student("Maria", 102, "Computer Science");
        students[2] = new Student("John", 103, "Software Engineering");
        students[3] = new Student("Anna", 104, "Cybersecurity");
        students[4] = new Student("David", 105, "IT");

        students[0].updateGPA(3.8);
        students[1].updateGPA(3.4);
        students[2].updateGPA(3.9);
        students[3].updateGPA(3.2);
        students[4].updateGPA(3.6);

        students[0].addCredits(90);
        students[1].addCredits(75);
        students[2].addCredits(100);
        students[3].addCredits(60);
        students[4].addCredits(85);

        System.out.println("STUDENT INFORMATION");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
            System.out.println();
        }

        Course course = new Course("Java Programming", "Mr. Smith", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("COURSE INFORMATION");
        System.out.println(course);

        System.out.println("\nHIGHEST CREDIT STUDENT");
        System.out.println(course.highestCreditStudent());

        System.out.println("\nHIGHEST GPA STUDENT");
        System.out.println(getTopStudent(students));

        System.out.println("\nNUMBER OF HONORS STUDENTS");
        System.out.println(countHonors(students));

        System.out.println("\nTOTAL CREDITS");
        System.out.println(totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i].getCredits();
        }

        return total;
    }
}

