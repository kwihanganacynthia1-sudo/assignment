public abstract class Doctar {
    private String name;
    private int id;
    private int age;
    private String role;

    public Doctar(String name, int id, int age, String role) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.role = role;
    }

    public Doctar(String name, int id, int age, String role, String shift, double salary) {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
