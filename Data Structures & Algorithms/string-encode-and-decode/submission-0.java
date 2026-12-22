class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str.length()).append('*').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int j = str.indexOf('*', i);
            int n = Integer.parseInt(str.substring(i, j));
            ans.add(str.substring(j + 1, j + 1 + n));
            i =  j + 1 + n;
        }

        return ans;
    }
}
