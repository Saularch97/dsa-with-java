package array;

import java.util.Arrays;

public class PrefixSum {

    public static void main(String[] args) {
        PrefixSum ps = new PrefixSum();
        int[] result = ps.productExceptSelf(new int[]{3,4,5,6});
        // System.out.println(Arrays.toString(result));
    }

    public int[] productExceptSelf1(int[] nums) {
        int n = nums.length;
        int pre[] = new int[n];
        int suff[] = new int[n];
        pre[0] = 1;
        suff[n - 1] = 1;
        
        for(int i = 1; i < n; i++) {
            // 1,2,3,4
            pre[i] = pre[i - 1] * nums[i - 1];
        }

        System.out.println("O que é prefixo: --> soma de todos os elementos antes do índice i");
            // 1,2,3,4
            // [1, 1, 2, 6]
        System.out.println(Arrays.toString(pre));
        
        System.out.println("-----");
        for(int i = n - 2; i >= 0; i--) {
            suff[i] = suff[i + 1] * nums[i + 1];
        }

        System.out.println("o que é sufixo: --> soma de todos os elementos depois do índice i");
        // 3,4,5,6 
        // [3, 12, 50, 360]
        System.out.println(Arrays.toString(suff));
        
        int ans[] = new int[n];
        for(int i = 0; i < n; i++) {
            ans[i] = pre[i] * suff[i];
        }
        return ans;
    }

    // Space optimized approach
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        Arrays.fill(ans, 1);
        
        int prefix = 1;
       
        for(int i = 0; i < n; i++) {
            ans[i] = ans[i] * prefix;
            // 0            
            // produto de todos os elementos antes do índice i
            // 3,4,5,6 
            // na primeira rodada o produto de todos os elementos antes do indice zero é o proprio numero
            // no caso 3
            
            // o produto de um conjunto vazio é 1 por isso tudo a esquerda do primeiro elemento é 1
            // matemática discreta
            //  3, 4,  5,  6 
            // [1, 3, 12, 60]
            prefix = prefix * nums[i];

            System.out.println("prefix na rodada " + i + " é igual a: " + prefix);
        }

        int suffix = 1;

        for(int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * suffix;
            // produto de todos os elementos depois do índice i
            suffix = suffix * nums[i];
        }
       
        return ans;
    }
}
