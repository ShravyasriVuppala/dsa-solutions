import heapq
class Solution:
    def nthUglyNumber(self, n: int) -> int:
        # BFS + visited set
        min_heap = [1] # initialize queue with 1
        visited = {1}  # initialize visited set with 1
        
        factors = [2, 3, 5] # each ugly number formed will be multiplied with these to form next set of ugly numbers

        for _ in range(n):
            ugly = heapq.heappop(min_heap)

            for factor in factors:
                next_num = ugly * factor

                if next_num not in visited:
                    heapq.heappush(min_heap, next_num)
                    visited.add(next_num)
        
        return ugly
if __name__ == "__main__":
    solution = Solution()
    print(solution.nthUglyNumber(10))