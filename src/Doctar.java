public class Doctar extends Person {
    private String name;
    private int id;
    private int age;
    private String role;


    public Doctar(String name, int age, int id, String role) {
        super(name, age, id);

    }

    public Doctar(String name, int age, int id, String name1, int id1, int age1, String role) {
        super(name, age, id);
        this.name = name1;
        this.id = id1;
        this.age = age1;
        this.role = role;
    }


    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getRole() {
        return role;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Doctar{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                ", role='" + role + '\'' +
                '}';
    }
}



