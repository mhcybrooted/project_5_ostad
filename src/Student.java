public final class Student {
    private final long id;
    private final String fullName;
    private final String bloodGroup;
    private final float cgpa;
    
    public Student(long id, String fullName, String bloodGroup, float cgpa) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (cgpa < 0.0 || cgpa > 4.0) {
            throw new IllegalArgumentException("CGPA must be 0.0 to 4.0");
        }
        this.id = id;
        this.fullName = fullName.trim();
        this.bloodGroup = bloodGroup == null ? "" : bloodGroup.trim();
        this.cgpa = cgpa;
    }
    
    public long getId() { 
        return id; 
    }
    
    public String getFullName() { 
        return fullName; 
    }
    
    public String getBloodGroup() { 
        return bloodGroup; 
    }
    
    public float getCgpa() { 
        return cgpa; 
    }
    
    public void print() {
        System.out.println("Id: " + id + ", Name: " + fullName + ", Blood Group: " + bloodGroup + ", CGPA: " + cgpa);
    }
    
    public boolean matches(String query) {
        if (query == null) return false;
        query = query.trim();
        String[] parts = fullName.split("\\s+");
        if (parts.length == 1) {
            return !bloodGroup.isEmpty() && bloodGroup.equalsIgnoreCase(query);
        } else {
            String lastName = parts[parts.length - 1];
            return lastName.equalsIgnoreCase(query) || 
                   (!bloodGroup.isEmpty() && bloodGroup.equalsIgnoreCase(query));
        }
    }
}
