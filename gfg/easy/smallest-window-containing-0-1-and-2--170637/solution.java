class Solution {
    public int smallestSubstring(String s) {


    int left =0;
    int freq[] = new int[3];
    int minLength = Integer.MAX_VALUE;
    
    for(int right =0;right<s.length();right++){
        
        freq[s.charAt(right)-'0']++;
        
        while(freq[0]>0 && freq[1]>0 && freq[2]>0){
            
            minLength = Math.min(minLength ,right-left+1);
            
            freq[s.charAt(left)- '0']--;
            left++;
            
        }
        
        
        
    }


  return minLength == Integer.MAX_VALUE ? -1: minLength;
         
    }
};
