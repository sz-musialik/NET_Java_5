package backpack;

public class Main {
    public static void main(String[] args) {
        int n = 6;                  // Liczba rodzajow przedmiotow
        int seed = 111;             // Ziarno
        int lowerBound = 1;         // Dolny zakres przedzialu losowania (v_i, w_i >= 1)
        int upperBound = 10;        // Gorny zakres przedzialu losowania (v_i, w_i <= 10)
        int pojemnoscPlecaka = 20;  // Maksymalna pojemnosc plecaka

        Problem problem = new Problem(n, seed, lowerBound, upperBound);

        System.out.println(problem);

        Result wynik = problem.Solve(pojemnoscPlecaka);

        System.out.println("Pojemnosc plecaka (C) = " + pojemnoscPlecaka);
        System.out.println(wynik);
    }
}