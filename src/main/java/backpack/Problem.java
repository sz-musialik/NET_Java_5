package backpack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Problem {
    private final int n;
    private final long seed;
    private final int lowerBound;
    private final int upperBound;
    private final List<Item> przedmioty;

    public Problem(int n, long seed, int lowerBound, int upperBound) {
        this.n = n;
        this.seed = seed;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.przedmioty = new ArrayList<>();
        generateInstance();
    }

    public Problem(int n, int lowerBound, int upperBound) {
        this(n, new Random().nextInt(), lowerBound, upperBound);
    }

    private void generateInstance() {
        Random rand = new Random(this.seed);

        int range = this.upperBound - this.lowerBound + 1;

        for (int i = 0; i < n; i++) {
            int waga = rand.nextInt(range) + this.lowerBound;
            int wartosc = rand.nextInt(range) + this.lowerBound;

            przedmioty.add(new Item(i + 1, wartosc, waga));
        }
    }

    public Result Solve(int capacity) {
        List<Item> przedmioty_kopia = new ArrayList<>(przedmioty);

        przedmioty_kopia.sort((a, b) ->
            Double.compare(
                b.getWartosc() / (double) b.getWaga(),
                a.getWartosc() / (double) a.getWaga()
            )
        );

        int[] ilosciItemow = new int[przedmioty.size()];
        int pozostalaPojemnosc = capacity;
        int sumarycznaWartosc = 0;

        for (int i = 0; i < przedmioty_kopia.size(); i++) {
            if (pozostalaPojemnosc <= 0) {
                break;
            }

            Item p = przedmioty_kopia.get(i);

            int ileSztuk = pozostalaPojemnosc / p.getWaga();

            if (ileSztuk > 0) {
                int oryginalnyIndeks = przedmioty.indexOf(p);

                ilosciItemow[oryginalnyIndeks] = ileSztuk;
                sumarycznaWartosc += ileSztuk * p.getWartosc();
                pozostalaPojemnosc -= ileSztuk * p.getWaga();
            }
        }

        return new Result(sumarycznaWartosc, ilosciItemow, przedmioty);
    }


    // Przeciazona metoda toString()
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("Liczba rodzajow przedmiotow (n): ").append(n).append("\n");
        sb.append("Ziarno (seed) losowania: ").append(seed).append("\n");
        sb.append("Zakres losowania: <").append(lowerBound).append(", ").append(upperBound).append(">\n");
        sb.append("-----------------------------------------\n");
        sb.append("Wygenerowane rodzaje przedmiotow:\n");
        for (Item p : przedmioty) {
            sb.append("  ").append(p).append("\n");
        }
        sb.append("=========================================");
        return sb.toString();
    }
}