class Solution:
    def mostCommonWord(self, paragraph: str, banned: List[str]) -> str:
        nopunc = ""
        for i in paragraph:
            if i.isalpha() or i.isspace(): nopunc+=i
            else: nopunc+= ' '
        words = nopunc.lower().split(sep=" ")
        freq = dict()
        for word in words:
            if word in banned or len(word)==0: continue
            if word in freq.keys():
                freq[word]+=1
            else: freq[word] = 1
        print(freq)
        highest = 0
        mostrep = ""
        for k in freq.keys():
            if freq[k]>highest:
                mostrep = k
                highest = freq[k]
        return mostrep