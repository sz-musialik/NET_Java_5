package backpack;

import java.util.List;

public class Result {
    private final int maksymalnaWartosc;
    private final int[] ilosciItemow;
    private final List<Item> listaReferencyjna;

    public Result(int maksymalnaWartosc, int[] ilosciItemow, List<Item> listaReferencyjna) {
        this.maksymalnaWartosc = maksymalnaWartosc;
        this.ilosciItemow = ilosciItemow;
        this.listaReferencyjna = listaReferencyjna;
    }

//    public int getMaksymalnaWartosc() {
//        return maksymalnaWartosc;
//    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=========================================\n");
        sb.append("Najwyzsza mozliwa wartosc: ").append(maksymalnaWartosc).append("\n");
        sb.append("-----------------------------------------\n");
        sb.append("Zawartosc plecaka:\n");

        boolean czyPusty = true;
        for (int i = 0; i < ilosciItemow.length; i++) {
            if (ilosciItemow[i] > 0) {
                Item p = listaReferencyjna.get(i);
                sb.append("  -> Item ID ").append(p.getId())
                  .append(": sztuk ").append(ilosciItemow[i])
                  .append(" (Laczna waga: ").append(p.getWaga() * ilosciItemow[i]).append(")\n");
                czyPusty = false;
            }
        }
        if (czyPusty) {
            sb.append("  -> Plecak jest pusty.\n");
        }
        sb.append("=========================================");
        return sb.toString();
    }
}