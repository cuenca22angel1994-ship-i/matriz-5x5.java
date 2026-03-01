package tarea_semana_11;

public class TAREA_SEMANA_11 {
    public static void main(String[] args) {
        // vaores
        int[][] matriz = {
            {2, 4, 6, 8, 10},
            {12, 14, 16, 18, 20},
            {22, 24, 26, 28, 30},
            {32, 34, 36, 38, 40},
            {42, 44, 46, 48, 50}
        };

        System.out.println("--- Matriz Generada ---");
        imprimirMatriz(matriz);
    }

    public static void imprimirMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println(); // Salto de línea por cada fila
        }
    }
}
  
    

   
