public class TeacherUser extends User {

    private String designation;
    private String department;

    public TeacherUser(String id, String name, String email, String designation, String department) {
        super(id, name, email);
        this.designation = designation;
        this.department = department;
    }

    // Getter & Setter 
    public String getDesignation() { 
        return designation; 
    }

    public void setDesignation(String designation) { 
        this.designation = designation; 
    }

    // Getter & Setter for department
    public String getDepartment() { 
        return department; 
    }

    public void setDepartment(String department) { 
        this.department = department; 
    }

    // Showing teacher info 
    @Override
    public void showInfo() {
        System.out.println("Teacher Information:");
        System.out.println("ID          : " + getId());
        System.out.println("Name        : " + getName());
        System.out.println("Email       : " + getEmail());
        System.out.println("Designation : " + designation);
        System.out.println("Department  : " + department);
    }
}
