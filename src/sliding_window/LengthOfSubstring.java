package sliding_window;

import java.util.HashMap;
import java.util.Map;

public class LengthOfSubstring {
    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        Map<Character, Integer> charIndex = new HashMap<>();
        int maxLength = 0;
        int left = 0;
        // aa
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // a | a
            
            if (charIndex.containsKey(c)) {
                left = Math.max(left, charIndex.get(c) + 1);
            }
            
            // a, 0
            charIndex.put(c, right);
            // 1
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
}