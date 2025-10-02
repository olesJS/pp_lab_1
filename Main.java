import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        int n;

        if (args[0].matches("\\d+")) {
            n = Integer.parseInt(args[0]);
            if (n < 0) return;
        } else {
            System.out.println("Помилка в числі N");
            return;
        }

        if (n == 0) {
            System.out.println("Немає чисел Люка для N = 0");
            return;
        }

        ChysloLyuka[] chyslaLyuka = new ChysloLyuka[n + 1];

        chyslaLyuka[0] = new ChysloLyuka(BigInteger.valueOf(2), 1);
        chyslaLyuka[1] = new ChysloLyuka(BigInteger.valueOf(1), 2);

        for (int i = 2; i < n + 1; i++) {
            BigInteger znach = chyslaLyuka[i - 2].otrymatuZnachennya().add(chyslaLyuka[i - 1].otrymatuZnachennya());
            chyslaLyuka[i] = new ChysloLyuka(znach, i + 1);
        }

        System.out.println("Перші " + n + " чисел Люка:");
        for (int j = 0; j < n; j++) {
            System.out.print(chyslaLyuka[j].otrymatuZnachennya() + " ");
        }

        BigInteger sumaKvadrativ = BigInteger.ZERO;

        System.out.printf("\n\nСума квадратів перших " + n + " чисел Люка (ітераційно):\n𝝨(Ln)^2 = ");
        for (int k = 0; k < n; k++) {
            sumaKvadrativ = sumaKvadrativ.add(chyslaLyuka[k].otrymatuKvadratZnachennya());
            System.out.print(chyslaLyuka[k].otrymatuKvadratZnachennya());

            if (n - k > 1) {
                System.out.print(" + ");
            }
        }
        System.out.print(" = " + sumaKvadrativ);

        System.out.println("\n\nСума квадратів перших " + n + " чисел Люка (через формулу):");
        BigInteger sumaKvadrativ2 = chyslaLyuka[n].otrymatuZnachennya()
                        .multiply(chyslaLyuka[n - 1].otrymatuZnachennya())
                        .add(BigInteger.valueOf(2));
        System.out.println("𝝨(Ln)^2 = " + chyslaLyuka[n].otrymatuZnachennya() + " * " + chyslaLyuka[n - 1].otrymatuZnachennya() + " + 2 = " + sumaKvadrativ2);
    }
}