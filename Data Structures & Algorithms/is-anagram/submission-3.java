class Solution {
    public boolean isAnagram(String s, String t) {
        //we should create a frequency counter and then compare both counters

       Map<Character, Integer> counter1 = new HashMap<>();
        
        for (char ch : s.toCharArray()){

            if (counter1.get(ch) != null){
                counter1.put(ch, counter1.get(ch) + 1);
            }else {
                counter1.put(ch, 1);
            }
        }

        Map<Character, Integer> counter2 = new HashMap<>();
        
        for (char ch : t.toCharArray()){

            if (counter2.get(ch) != null){
                counter2.put(ch, counter2.get(ch) + 1);
            }else {
                counter2.put(ch, 1);
            }
        }

        return counter1.equals(counter2);

        
    }
}
