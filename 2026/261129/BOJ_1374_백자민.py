import sys
from heapq import heappush, heappop

input = lambda:sys.stdin.readline().rstrip()

def main():
    n = int(input())
    lst = []
    for _ in range(n):
        _,s,e = map(int, input().split())
        lst.append((s,e))

    heap = []
    for (s,e) in sorted(lst, key=lambda x: x[0]):
        if heap and heap[0]<=s:
            heappop(heap)
        heappush(heap, e)

    print(len(heap))


if __name__=="__main__":
    main()