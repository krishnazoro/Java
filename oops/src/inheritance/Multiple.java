package inheritance;

interface Father {

    void property();
}

interface Mother {

    void care();
}

class Child implements Father, Mother {

    public void property() {
        System.out.println("Father's property");
    }

    public void care() {
        System.out.println("Mother's care");
    }
}

public class Multiple {

    public static void main(String[] args) {

        Child c = new Child();

        c.property();
        c.care();
    }
}