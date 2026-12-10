class Solution {
    int find(int x,Map<Integer,Integer> map)
    {
        if(map.get(x)!=x)
        {
            map.put(x,find(map.get(x),map));
        }
        return map.get(x);
    }
    
    public int minOperations(int[] nums) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums)
            {
                map.put(num,num);
            }
        int ans = 0;
        for(int i = 0;i<n/2;i++)
        {
            int a=nums[i];
            int b=nums[n-i-1];
            
            int pa=find(a,map);
            int pb=find(b,map);
            
            if(pa!=pb)
            {
                map.put(pa,pb);
                ans++;
            }
        }

        return ans;
    }
}