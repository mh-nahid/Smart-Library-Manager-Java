public class StudentUser extends User {

    private String department;
    private int year;

    public StudentUser(String id, String name, String email, String department, int year) {
        super(id, name, email);
        this.department = department;
        this.year = year;
    }

    // Getter & Setter for department
    public String getDepartment() { 
        return department; 
    }

    public void setDepartment(String department) { 
        this.department = department; 
    }

    // Getter & Setter for year
    public int getYear() { 
        return year; 
    }

    public void setYear(int year) { 
        this.year = year; 
    }

    // Showing student info 
    @Override
    public void showInfo() {
        System.out.println("Student Information:");
        System.out.println("ID     : " + getId());
        System.out.println("Name   : " + getName());
        System.out.println("Email  : " + getEmail());
        System.out.println("Dept   : " + department);
        System.out.println("Year   : " + year);
    }
}
