import java.util.HashMap;
import java.util.Map;

class Solution {
    public int romanToInt(String s) {
        // 1. Initialize the lookup map
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);
        
        int total = 0;
        int n = s.length();
        
        // 2. Iterate through the string
        for (int i = 0; i < n; i++) {
            int currentVal = romanMap.get(s.charAt(i));
            
            // Check if a next character exists and compare values
            if (i < n - 1 && currentVal < romanMap.get(s.charAt(i + 1))) {
                // Subtraction case (e.g., IV where 1 < 5)
                total -= currentVal;
            } else {
                // Standard addition case
                total += currentVal;
            }
        }
        
        return total;
    }
}