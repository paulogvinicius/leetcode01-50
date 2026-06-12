import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Criamos o mapa para guardar: Key = Número do array, Value = Índice do número
        Map<Integer, Integer> mapa = new HashMap<>();
        
        // Percorremos o array apenas uma vez
        for (int i = 0; i < nums.length; i++) {
            int complemento = target - nums[i];
            
            // Se o complemento já estiver no mapa, achamos a dupla!
            if (mapa.containsKey(complemento)) {
                return new int[] { mapa.get(complemento), i };
            }
            
            // Caso contrário, adicionamos o número atual e seu índice no mapa
            mapa.put(nums[i], i);
        }
        
        // Como o enunciado garante que sempre há uma solução, 
        // essa linha tecnicamente nunca será alcançada, mas é necessária para compilar.
        throw new IllegalArgumentException("Nenhuma solução encontrada");
    }
}
