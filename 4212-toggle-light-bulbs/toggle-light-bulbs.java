class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulb) {
        Collections.sort(bulb);
        List<Integer> ans = new ArrayList<>();
        
        int count = 1;
        for (int i = 0; i < bulb.size(); i++) {
            // If the next element is the same, increment the count
            if (i + 1 < bulb.size() && bulb.get(i).equals(bulb.get(i + 1))) {
                count++;
            } else {
                // Sequence ended: if toggled an odd number of times, the bulb stays ON
                if (count % 2 != 0) {
                    ans.add(bulb.get(i));
                }
                count = 1; // Reset count for the next distinct bulb
            }
        }
        
        return ans;
    }
}
