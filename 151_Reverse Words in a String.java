class Solution {
    public String reverseWords(String s) {
        // Trim leading/trailing spaces and split by one or more spaces
        String[] words = s.trim().split("\\s+");
        StringBuilder out = new StringBuilder();
        
        // Loop backwards through the words array
        for (int i = words.length - 1; i > 0; i--) {
            out.append(words[i]).append(" ");
        }
        
        // Append the final word (index 0) to avoid a trailing space
        return out.append(words[0]).toString();
    }
}