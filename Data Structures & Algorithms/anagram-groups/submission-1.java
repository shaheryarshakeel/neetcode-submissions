class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> listBySortedString = new HashMap<>();

        for (String str : strs){

            char[] sortedStr = str.toCharArray();

            Arrays.sort(sortedStr);

            String sorted = String.valueOf(sortedStr);

            if (listBySortedString.containsKey(sorted)){
                listBySortedString.get(sorted).add(str);
            }else{
                listBySortedString.put(sorted, new ArrayList<>(List.of(str)));
            }
        }

        return new ArrayList(listBySortedString.values());
    }
}
