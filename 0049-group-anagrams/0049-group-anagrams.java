class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> map = new HashMap<>();

        for(int i = 0; i<strs.length; i++){
            String st = strs[i];
            char[] ch = st.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);

            if(!map.containsKey(key)){
                map.put(key , new ArrayList<>());
            }

            map.get(key).add(st);
        }

        return new ArrayList<>(map.values());
    }
}