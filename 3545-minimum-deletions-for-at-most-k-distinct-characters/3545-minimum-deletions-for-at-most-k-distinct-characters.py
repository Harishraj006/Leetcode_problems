class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        freq=Counter(s);
        if(len(freq)<=k):
            return 0;
        arr=sorted(freq.values());
        remove=len(freq)-k;
        count=0;
        for i in range(remove):
            count+=arr[i];
        return count;
        