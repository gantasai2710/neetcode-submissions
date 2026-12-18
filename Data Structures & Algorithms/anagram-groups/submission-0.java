class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> res = new HashMap<>();
        for(String str : strs){
            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            String sorted = new String(ch);
            res.putIfAbsent(sorted,new ArrayList<>());
            res.get(sorted).add(str);
        }
        return new ArrayList<>(res.values());
    }
}
