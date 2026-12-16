class Solution {
    public int maxRepeating(String sequence, String word) {
        String st=word;
        int ans=0;
        while(sequence.contains(st)){
            st+=word;
        ans++;
        }
        return ans;
    }
}