class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()){
            return false;
        }

        int[] arr = new int[26];

        for (char ch : s.toCharArray()){
            arr[(int)ch - 'a']++;
        }

        for (char ch : t.toCharArray()){
            arr[(int)ch - 'a']--;
        }

        for(int count : arr){
            if (count != 0){
                return false;
            }
        }
        return true;
    }
}
