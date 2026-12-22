class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(Character key:map.keySet()){
            pq.add(map.get(key));
        }
        int sum=0;
        while(pq.size()>k){
            sum+=pq.poll();
        }
        return sum;
    }
}