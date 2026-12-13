class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        int i = 0;
        while(i <= haystack.length() - needle.length()){
            boolean t = true;
            if(haystack.charAt(i) == needle.charAt(0)){
                int start = i;
                for(int j = 1; j < needle.length(); j++){
                    if(needle.charAt(j) != haystack.charAt(i + j)){
                        t = false;
                        break;
                    }
                }
                if(t){
                    return start;
                }
            }
            i++;
        }
        return -1;
    }
}
