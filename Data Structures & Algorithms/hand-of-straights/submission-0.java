class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0) {
            return false;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for(int i : hand) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        while(!map.isEmpty()) {
            int first = map.firstKey();
            int count = map.get(first);

            for(int i =0 ; i< groupSize; i++) {
                int current = first + i;

                if(!map.containsKey(current) || map.get(current) < count) {
                    return false;
                }

                int remaining = map.get(current) - count;

                if(remaining == 0) {
                    map.remove(current);
                } else {
                    map.put(current, remaining);
                }
            }
        }
        return true;
    }
}