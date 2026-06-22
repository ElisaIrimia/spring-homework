package week_4;
class Vehicul {
    private String marca;
    private int an;

    Vehicul(String marca, int an) {
        setMarca(marca);
        setAn(an);
    }

    public String getMarca() {
        return marca;
    }

    public int getAn() {
        return an;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAn(int an) {
        if (an < 1886 || an > 2025) {
            System.out.println("Invalid year! Setting default to 2000.");
            this.an = 2000;
        } else {
            this.an = an;
        }
    }
}

class Masina extends Vehicul {
    private String model;

    Masina(String marca, String model, int an) {
        super(marca, an);
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    void displayInfo() {
        System.out.println("Car: " + getMarca() + " " + getModel() + " (" + getAn() + ")");
    }
}

public class Ex4 {
    public static void main(String[] args) {
        Masina masina = new Masina("Toyota", "Corolla", 1800);
        masina.displayInfo();
    }
}