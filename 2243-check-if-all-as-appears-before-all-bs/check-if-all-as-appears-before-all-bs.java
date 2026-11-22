class Solution {
    public boolean checkString(String s)
    {
        // char arr[] = s.toCharArray();
        // int i = 0;
        // while(arr[i]!='b' && i<arr.length)
        // {
        //     i++;
        // }
        // for(int j=i;j<arr.length;j++)
        // {
        //     if(arr[j]=='a')
        //     {
        //         return false;
        //     }
        // }
        // return true;
        if(s.contains("ba"))
        {
            return false;
        }
        else
        {
            return true;
        }
    }
}