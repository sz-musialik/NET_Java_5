package backpack;

public class Item {
    private final int id;
    private final int wartosc;
    private final int waga;

    public Item(int id, int wartosc, int waga) {
        this.id = id;
        this.wartosc = wartosc;
        this.waga = waga;
    }

    public int getId() {
        return id;
    }

    public int getWartosc() {
        return wartosc;
    }

    public int getWaga() {
        return waga;
    }

    @Override
    public String toString() {
        return "Przedmiot ID " + id + " -> [Wartosc: " + wartosc + ", Waga: " + waga + "]";
    }
}