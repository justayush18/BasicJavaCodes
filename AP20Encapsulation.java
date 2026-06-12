public class AP20Encapsulation {
    private int id;
    private String name ;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        AP20Encapsulation ap = new AP20Encapsulation();
        ap.setId(12);
        System.out.println(ap.getId());
        ap.setName("Ayush");
        System.out.println(ap.getName());
    }
}