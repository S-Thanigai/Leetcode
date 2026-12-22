class Solution {
    public int minDeletion(String s, int k)
    {
        int arr[] = new int[26];
        for(char ch:s.toCharArray())
        {
            arr[ch-'a']++;
        }
        Arrays.sort(arr);
        int minD = 0;
        int dis = 0;
        for(int i=0;i<26;i++)
        {
            if(arr[i]!=0)
            {
                dis+=1;
            }
        }
        if(dis<=k)
        {
            return minD;
        }
        for(int i=0;i<26;i++)
        {
            if(arr[i]!=0)
            {
                minD+=arr[i];
                dis-=1;
            }
            if(dis<=k)
            {
                break;
            }
        }
        return minD;
    }
}