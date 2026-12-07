import java.util.ArrayList;
import java.util.Scanner;
class Person {
    protected String name;
    protected String contact;

    public void setName(String name) {
        this.name = name.trim();
    }

    public void setContact(String contact) {
        this.contact = contact.trim();
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }
}

class Student extends Person {
    private String studentId;
    private int monthsStaying;

    public void setStudentId(String studentId) {
        this.studentId = studentId.trim().toUpperCase();
    }

    public void setMonthsStaying(int monthsStaying) {
        this.monthsStaying = monthsStaying;
    }

    public boolean isValidContact() {
        if (contact.length() != 10) return false;

        for (int i = 0; i < contact.length(); i++) {
            char ch = contact.charAt(i);
            if (ch < '0' || ch > '9') return false;
        }
        return true;
    }

    public String getFirstName() {
        return name.contains(" ")
                ? name.substring(0, name.indexOf(" "))
                : name;
    }

    public boolean isLongTermStudent() {
        return monthsStaying >= 6;
    }

    public boolean matches(String keyword) {
        if (studentId.equalsIgnoreCase(keyword)) return true;
        return name.toLowerCase().contains(keyword.toLowerCase());
    }

    public String getStudentId() { return studentId; }
    public int getMonthsStaying() { return monthsStaying; }
}

class Room {
    public static final int NON_AC = 1, AC = 2, PREMIUM = 3;

    private int roomType;
    private String roomTypeName;
    private double baseRent;
    private boolean mealPlanIncluded;

    public void setRoomType(int roomType) {
        this.roomType = roomType;

        if (roomType == NON_AC) {
            roomTypeName = "Non-AC Room";
            baseRent = 5000.0;
        } else if (roomType == AC) {
            roomTypeName = "AC Room";
            baseRent = 8000.0;
        } else if (roomType == PREMIUM) {
            roomTypeName = "Premium Room";
            baseRent = 12000.0;
        }
    }

    public void setMealPlanIncluded(boolean mealPlanIncluded) {
        this.mealPlanIncluded = mealPlanIncluded;
    }

    public double getRentPerMonth() {
        return mealPlanIncluded ? baseRent + 2500.0 : baseRent;
    }

    public String getRoomLabel() {
    return roomTypeName;
}

    public boolean isPremiumCategory() {
        return roomTypeName.equals("Premium Room");
    }

    public int getRoomType() { return roomType; }

    public String getRoomTypeName() { return roomTypeName; }

    public boolean hasMealPlan() { return mealPlanIncluded; }
}

class Bill {
    private Student student;
    private Room room;

    private double baseRent, securityDeposit, discount, lateFee, finalAmount;
    private String discountReason = "None";
    

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    
    public void calculateBill() {
        int months = student.getMonthsStaying();

        baseRent = room.getRentPerMonth() * months;
        securityDeposit = room.getRentPerMonth();

        if (student.isLongTermStudent() && room.isPremiumCategory()) {
            discount = baseRent * 0.15;
            discountReason = "Long-Term Premium Discount (15%)";
        } else if (student.isLongTermStudent()) {
            discount = baseRent * 0.10;
            discountReason = "Semester Discount (10%)";
        } else if (room.isPremiumCategory()) {
            discount = baseRent * 0.05;
            discountReason = "Premium Room Benefit (5%)";
        }

        finalAmount = baseRent - discount + securityDeposit;
    }

   public void printReceipt() {
    System.out.println("HOSTEL RENT BILL");
    System.out.println("------------------------");

    System.out.println("Student Name : " + student.getName());
    System.out.println("Student ID   : " + student.getStudentId());

    System.out.println("Room Type    : " + room.getRoomTypeName());

    if (room.hasMealPlan()) {
        System.out.println("Meal Plan    : Yes");
    } else {
        System.out.println("Meal Plan    : No");
    }

    System.out.println("Base Rent    : Rs " + baseRent);
    System.out.println("Security Dep.: Rs " + securityDeposit);

    if (!discountReason.equals("None")) {
        System.out.println("Discount     : Rs " + discount);
    }

   System.out.println("------------------------");
    System.out.println("Total Amount : Rs " + finalAmount);
} public Student getStudent() {
    return student;
}
}
class Hostel {
    private ArrayList<Bill> billRecords = new ArrayList<>();

    public void addBill(Bill bill) {
        billRecords.add(bill);
    }

    public boolean isEmpty() {
        return billRecords.isEmpty();
    }

    public void printDirectory() {
        if (isEmpty()) {
            System.out.println("\nNo students registered yet.");
            return;
        }

        System.out.println("\n------------------------------");
        System.out.printf("%-5s %-20s %-10s %-10s%n",
                "No.", "Name", "ID", "Months");
        System.out.println("------------------------------");

        int i = 1;
        for (Bill b : billRecords) {
            Student s = b.getStudent();
            System.out.printf("%-5d %-20s %-10s %-10d%n",
                    i++, s.getName(), s.getStudentId(), s.getMonthsStaying());
        }
    }

    public Bill searchByKeyword(String keyword) {
        for (Bill b : billRecords) {
            if (b.getStudent().matches(keyword)) {
                return b;
            }
        }
        return null;
    }
}

public class Project {
    private static Scanner sc = new Scanner(System.in);
    private static Hostel hostel = new Hostel();
    private static int billCounter = 1000;

    public static void main(String[] args) {
        System.out.println("\n***** SUNRISE HOSTEL SYSTEM *****\n");

        boolean running = true;

        while (running) {
            System.out.println("\n1. Register New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student ");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1: registerStudent(); break;
                case 2: hostel.printDirectory(); break;
                case 3: searchStudent(); break;
                case 4:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private static void registerStudent() {
        System.out.println("\n--- Register Student ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        System.out.print("Months: ");
        int months = Integer.parseInt(sc.nextLine().trim());

       System.out.println("Room Types:");
       System.out.println("1. Non-AC Room");
       System.out.println("2. AC Room");
       System.out.println("3. Premium Room");
       System.out.print("Choose Room Type: ");

       int roomChoice = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Meal plan (yes/no): ");
        boolean meal = sc.nextLine().equalsIgnoreCase("yes");

        Student s = new Student();
        s.setName(name);
        s.setStudentId(id);
        s.setContact(contact);
        s.setMonthsStaying(months);

        Room r = new Room();
        r.setRoomType(roomChoice);
        r.setMealPlanIncluded(meal);

        Bill b = new Bill();
        b.setStudent(s);
        b.setRoom(r);
        b.calculateBill();

        hostel.addBill(b);
        billCounter++;

      b.printReceipt();
    }

    private static void searchStudent() {
        System.out.print("\nEnter keyword: ");
        String key = sc.nextLine();

        Bill b = hostel.searchByKeyword(key);

        if (b == null) {
            System.out.println("Not found.");
        } else {
            b.printReceipt();
        }
    }
}