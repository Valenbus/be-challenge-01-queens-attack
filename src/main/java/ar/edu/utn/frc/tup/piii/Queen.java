package ar.edu.utn.frc.tup.piii;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Queen {

    /*
     * Complete the 'queensAttack' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. INTEGER k
     *  3. INTEGER r_q
     *  4. INTEGER c_q
     *  5. 2D_INTEGER_ARRAY obstacles
     */
    public Integer queensAttack(Integer n, Integer k, Integer r_q, Integer c_q, List<List<Integer>> obstacles) {
        // Write your code here
        /*conviertp la lista de obstaculos en hashSet, para que sea mas facil preguntar si la casilla
         * esta ocupada */
        Set<String> obstacleSet = new HashSet<>();
        if(obstacles != null){
        for (List<Integer> obs : obstacles) {
            int row = obs.get(0);
            int col = obs.get(1);
            obstacleSet.add(row + "," + col);
        }}

        //ahora hago un arreglo bidimensional que tenga las direcciones de la reina

        int[][] direcciones = {
                {1, 0}, {-1, 0}, {0, 1}, {0, -1},
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        };

        int contador = 0;

        //aca recorro cada direccion
        for (int[] dir : direcciones) {
            int r = r_q + dir[0];
            int c = c_q + dir[1];


            //ahora, que frene cuando encuentre un obstaculo o un borde
            //mientras la fila sea mayor o igual a uno y la fila sea menor al numero de tamanio del tablero,
            // la columna sea mayor o igual a uno y NO contenga un obstaculo, que avance.
            while (r >= 1 && r <= n && c >= 1 && c <= n &&!obstacleSet.contains(r + "," + c)) {
                contador++;
                r += dir[0];
                c += dir[1];
            }
        }
        System.out.println(contador);
        return contador;
    }
}

