class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];

        for(int i = 0; i<bulbs.size(); i++){
            int index = bulbs.get(i);

            if(arr[index] == 0){
                arr[index] = index;
            }

            else{
                arr[index] = 0;
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i<arr.length; i++){
            if(arr[i] != 0){
                list.add(arr[i]);
            }
        }

        return list;
    }
}