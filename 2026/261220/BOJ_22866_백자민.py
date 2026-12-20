import sys

input = lambda:sys.stdin.readline().rstrip()

def main():
    n = int(input())
    h = list(map(int, input().split()))
    cnt = [0]*n
    res = [int(1e9)]*n

    #왼
    stack = []
    for idx, j in enumerate(h):
        while stack:
            if h[stack[-1]]<=j:
                stack.pop()
            else:
                if abs(idx-res[idx])>abs(idx-stack[-1]):
                    res[idx]=stack[-1]
                break
        cnt[idx]+=len(stack)
        stack.append(idx)

    #오
    stack = []
    for idx, j in enumerate(reversed(h)):
        idx = n-1-idx
        while stack:
            if h[stack[-1]]<=j:
                stack.pop()
            else:
                if abs(idx-res[idx])>abs(idx-stack[-1]):
                    res[idx]=stack[-1]
                break
        cnt[idx]+=len(stack)
        stack.append(idx)


    for i in range(n):
        print(cnt[i], res[i]+1) if cnt[i]!=0 else print(cnt[i])

if __name__=="__main__":
    main()