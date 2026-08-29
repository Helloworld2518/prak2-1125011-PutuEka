abstract class Hewan {
    private String name;
    private int age;
    private String food;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void setAge(int age) {
        this.age = age;
    }

    int getAge() {
        return age;
    }

    void setFood(String food) {
        this.food = food;
    }

    String getFood() {
        return food;
    }

    public Hewan(String name, int age, String food) {
        this.name = name;
        this.age = age;
        this.food = food;
    }

    abstract void printSound();

    void printData() {
        System.out.println("Nama: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Makanan: " + getFood());
        // printSound();
    }
}

abstract class HewanLaut extends Hewan {
    double depth;

    void setDepths(double depth) {
        this.depth = depth;
    }

    double getDepth() {
        return depth;
    }

    HewanLaut(String name, int age, String food, double depth) {
        super(name, age, food);
        this.depth = depth;
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Kedalaman: " + getDepth());
    }

}

abstract class HewanDarat extends Hewan {
    int numberOfLegs;

    void setNumberOfLegs(int numberOfLegs) {
        this.numberOfLegs = numberOfLegs;
    }

    int getNumberOfLegs() {
        return numberOfLegs;
    }

    HewanDarat(String name, int age, String food, int numberOfLegs) {
        super(name, age, food);
        this.numberOfLegs = numberOfLegs;
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Jumlah Kaki: " + getNumberOfLegs());
    }

    public void move() {
        System.out.println("Cara Hewan Bergerak");
    }

}

abstract class HewanUdara extends Hewan {
    double wingspan;

    void setwingSpan(int wingspan) {
        this.wingspan = wingspan;
    }

    double getwingSpan() {
        return wingspan;
    }

    HewanUdara(String name, int age, String food, double wingspan) {
        super(name, age, food);
        this.wingspan = wingspan;
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Panjang Sayap: " + getwingSpan());
    }

}

class Anjing extends HewanDarat {
    Anjing(String name, int age, String food, int numberOfLegs) {
        super(name, age, food, numberOfLegs);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Guk Guk");
    }

}

class Kucing extends HewanDarat {
    Kucing(String name, int age, String food, int numberOfLegs) {
        super(name, age, food, numberOfLegs);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Meong Meong");
    }

}

class Tikus extends HewanDarat {
    Tikus(String name, int age, String food, int numberOfLegs) {
        super(name, age, food, numberOfLegs);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Cit Cit");
    }

}

class Ikan extends HewanLaut {

    Ikan(String name, int age, String food, double depth) {
        super(name, age, food, depth);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Blub Blub");
    }
}

class Hiu extends HewanLaut {

    Hiu(String name, int age, String food, double depth) {
        super(name, age, food, depth);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Splash");
    }
}

class Paus extends HewanLaut {

    Paus(String name, int age, String food, double depth) {
        super(name, age, food, depth);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Whistle");
    }
}

class Burung extends HewanUdara {
    Burung(String name, int age, String food, double wingspan) {
        super(name, age, food, wingspan);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Cuit Cuit");
    }
}

class Elang extends HewanUdara {
    Elang(String name, int age, String food, double wingspan) {
        super(name, age, food, wingspan);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Kreeee");
    }
}

class Bebek extends HewanUdara {
    Bebek(String name, int age, String food, double wingspan) {
        super(name, age, food, wingspan);
    }

    @Override
    void printSound() {
        System.out.println("Suara: Kwek Kwek");
    }
}

public class praktikum2 {
    public static void main(String[] args) {
        Hewan[] daftarHewan = new Hewan[] {
                new Anjing("Doggy", 3, "Tulang", 4),
                new Kucing("Milo", 2, "Ikan", 4),
                new Tikus("Jerry", 1, "Keju", 4),
                new Ikan("Nemo", 1, "Plankton", 15.0),
                new Hiu("Megalo", 10, "Daging", 500.0),
                new Paus("Bluey", 20, "Krill", 1000.0),
                new Burung("Pipit", 1, "Biji-bijian", 0.2),
                new Elang("Garuda", 5, "Daging", 2.1),
                new Bebek("Donald", 2, "Dedak", 0.8)
        };
        for (Hewan h : daftarHewan) {
            h.printData();
            h.printSound();
            System.out.println("----------------------------------------");
        }
    }

}
