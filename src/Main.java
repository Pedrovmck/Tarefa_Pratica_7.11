public class Main {
    public static void main(String[] args) {

        int[][] matriz = {{43,25,0},{65,6,100},{1,39,42}};

        exibirMatriz(matriz);


    }

    private static void exibirMatriz(int[][] matriz){

        for (int[] ints : matriz) {
            for (int anInt : ints) {
                System.out.print(anInt+" ");

            }
            System.out.println();
        }

    }
}