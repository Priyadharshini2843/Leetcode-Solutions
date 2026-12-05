class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);

                // Check if characters are consecutive
                if (Math.abs(c - top) == 1 ||
                    Math.abs(c - top) == 25) {

                    // Remove the top character
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            // Add current character
            stack.append(c);
        }

        return stack.toString();
    }
}