class Solution {
    public void func(String s, int idx, StringBuilder temp, List<String> ans) {
        if(idx == s.length()) {
            ans.add(temp.toString());
            return;
        }
        char ch = s.charAt(idx);
        if(ch >= '0' && ch <= '9') {
            temp.append(ch);
            func(s, idx + 1, temp, ans);
            temp.deleteCharAt(temp.length() - 1);
        }
        else {
            temp.append(Character.toLowerCase(ch));
            func(s, idx + 1, temp, ans);
            temp.deleteCharAt(temp.length() - 1);
            
            temp.append(Character.toUpperCase(ch));
            func(s, idx + 1, temp, ans);
            temp.deleteCharAt(temp.length() - 1);
        }
    }
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        func(s, 0, new StringBuilder(), ans);
        return ans;
    }
}