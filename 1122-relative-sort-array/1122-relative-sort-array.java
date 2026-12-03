class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Arrays.sort(arr1);
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<arr1.length; i++){
            map.put(arr1[i] , map.getOrDefault(arr1[i] , 0) + 1);
        }

        int[] arr = new int[arr1.length];
        int index = -1;

        for(int i = 0; i<arr2.length; i++){
            if(map.containsKey(arr2[i])){

                int value = map.get(arr2[i]);

                while(value > 0){
                    index++;
                    arr[index] = arr2[i];
                    value--;
                }

                map.remove(arr2[i]);
            }
        }

        for(int i = 0; i<arr1.length; i++){
            if(map.containsKey(arr1[i])){
                index++;
                arr[index] = arr1[i];
            }
        }

        return arr;
    }
}