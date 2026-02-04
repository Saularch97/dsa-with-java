package dp;

import java.util.Arrays;

public class CoinChange {
    public static void main(String[] args) {

        int f = 123;

        int r = 123 / 100;

        System.out.println(r);

        System.out.println(coinChange(new int[]{1,2,5}, 5));
    }

    public static int coinChange(int[] coins, int amount) {
        int[] minCoins = new int[amount + 1];

        // um array de 6 posições com o valor 6 que é um valor impossível de se obter a primeira vista

        Arrays.fill(minCoins, amount + 1);

        // Caso base
        minCoins[0] = 0;
        // 0  6  6  6  6  6
        // Vou calcular, em ordem, o menor número de moedas para formar 1, depois 2, depois 3… até 5
        // i é o valor que está tentando ser formado
        // coin, será a moeda que está sendo usada pra formar esse valor



        // minCoins[i - coin] -> O menor número de moedas para formar o valor que sobrou depois de usar essa moeda
        // 1 + minCoins[i - coin] -> 1 moeda (a atual) + quantas moedas eu precisei antes para formar o restante

        // “Se essa moeda cabe no valor atual, veja quantas moedas seriam necessárias se eu a usasse agora.
        //Se for melhor do que a solução que eu já tinha, atualize

        //1 + minCoins[i - coin] -> Uma moeda agora + a melhor solução do passado
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0) {   // i - coin é : Se eu usar essa moeda agora, quanto falta para completar o valor?
                    // minCoins[i] -> O menor número de moedas conhecido até agora para formar i
                    // 1 + minCoins[i - coin] -> Uma moeda agora + a melhor solução do passado
                    minCoins[i] = Math.min(minCoins[i], 1 + minCoins[i - coin]);
                }
            }
        }

        return minCoins[amount] != amount + 1 ? minCoins[amount] : -1;
    }
}
