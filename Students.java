public class Students {
    private int id;
    private String name;
    private String matric;
    private String department;
    private int level;
    private int cgpa;
    private String dob;
    public Students(final int id, final String name, final String matric, final String department, final int level, final int cgpa, final String dob) {
        this.id = id;
        this.name = name;
        this.matric = matric;
        this.department = department;
        this.level = level;
        this.cgpa = cgpa;
        this.dob = dob;
    }
    public int getId() {
        return id;
    }
    public void setId(final int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(final String name) {
        this.name = name;
    }
    public String getMatric() {
        return matric;
    }
    public void setMatric(final String matric) {
        this.matric = matric;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(final String department) {
        this.department = department;
    }
    public int getLevel() {
        return level;
    }
    public void setLevel(final int level) {
        this.level = level;
    }
    public int getCgpa() {
        return cgpa;
    }
    public void setCgpa(final int cgpa) {
        this.cgpa = cgpa;
    }
    public String getDob() {
        return dob;
    }
    public void setDob(final String dob) {
        this.dob = dob;
    }

    
}
