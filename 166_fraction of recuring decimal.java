import java.util.HashMap;

public class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        // Handle 0 edge case
        if (numerator == 0) return "0";
        
        StringBuilder res = new StringBuilder();
        
        // Handle signs
        if ((numerator < 0) ^ (denominator < 0)) {
            res.append("-");
        }
        
        // Convert to long to prevent overflow
        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);
        
        // Append integral part
        res.append(num / den);
        long remainder = num % den;
        if (remainder == 0) return res.toString();
        
        // Append decimal point
        res.append(".");
        
        // Track remainders to detect loops
        HashMap<Long, Integer> map = new HashMap<>();
        while (remainder != 0) {
            // If remainder seen before, insert parentheses for loop
            if (map.containsKey(remainder)) {
                int index = map.get(remainder);
                res.insert(index, "(");
                res.append(")");
                break;
            }
            
            // Save remainder position
            map.put(remainder, res.length());
            
            // Perform long division step
            remainder *= 10;
            res.append(remainder / den);
            remainder %= den;
        }
        
        return res.toString();
    }
}