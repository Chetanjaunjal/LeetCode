class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> mp = new HashMap<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }
        int count = 0;
        while (mp.size() > k) {
            int minFreq = Integer.MAX_VALUE;
            char minChar = ' ';
            for (Map.Entry<Character, Integer> entry : mp.entrySet()) {
                if (entry.getValue() < minFreq) {
                    minFreq = entry.getValue();
                    minChar = entry.getKey();
                }
            }
            mp.remove(minChar);
            count += minFreq;
        }
        return count;
    }
}