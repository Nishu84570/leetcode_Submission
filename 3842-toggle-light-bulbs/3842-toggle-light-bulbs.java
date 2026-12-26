class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();

        for(int i = 0; i<bulbs.size(); i++){
            if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }

            else{
                set.add(bulbs.get(i));
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int num : set){
            list.add(num);
        }

        return list;
    }
}