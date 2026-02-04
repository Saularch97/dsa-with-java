package array;

import java.util.*;

class Solution {
    int[] DIR = new int[]{0, 1, 0, -1, 0};

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length, n = mat[0].length;

        Queue<int[]> q = new ArrayDeque<>();

        for (int r = 0; r < m; ++r) {
            for (int c = 0; c < n; ++c) {
                if (mat[r][c] == 0) {
                    q.offer(new int[]{r, c});
                } else {
                    mat[r][c] = -1;
                }
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1]; // [1, 2]

            System.out.printf("🔍 Expandindo a partir de (%d, %d), valor = %d\n", r, c, mat[r][c]);

            // 0,0
            for (int i = 0; i < 4; ++i) {
                // 🧭 Como as direções são representadas
                // i   DIR[i] (Δlinha)	DIR[i+1] (Δcoluna)	Direção
                // 0	0	+1	👉 Direita
                // 1   +1	 0	👇 Baixo
                // 2	0	-1	👈 Esquerda
                // 3   -1	 0	☝ Cima
                int nr = r + DIR[i];
                // 0, 0 --> 0 + 1 --> 0, 1
                int nc = c + DIR[i+1];

                System.out.printf(" → Direção %d: (%d, %d)\n", i, nr, nc);

                if (nr < 0 || nr == m || nc < 0 || nc == n || mat[nr][nc] != -1) {
                    System.out.println("   ✘ Fora da matriz ou já visitado.");
                    continue;
                }

                mat[nr][nc] = mat[r][c] + 1;
                System.out.printf("   ✅ Atualizado (%d, %d) para %d\n", nr, nc, mat[nr][nc]);

                q.offer(new int[]{nr, nc});
            }
        }

        // [0, 1, -1]
        // [-1, -1, -1]
        // [-1, -1, 0]

        return mat;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        int[][] input = {
                {0,   0,  0},
                {-1, -1, -1},
                {-1, -1, -1}
        };

        int[][] result = s.updateMatrix(input);

        System.out.println("\n📦 Resultado final:");
        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}

