 

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        java.util.HashMap<String, List<String>> map = new java.util.HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            // Convert word into character array
            char[] arr = strs[i].toCharArray();
            // Sort characters
            Arrays.sort(arr);
            // Generate key
            String key = new String(arr);
            // Create a group if key doesn't exist
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            // Add original word to its group
            map.get(key).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}