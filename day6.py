import math
from collections import deque
from collections import defaultdict

nums = defaultdict(list)
num_edges = 0
with open("lights-grid.txt") as file:
    for line in file:
        for s in line.split():
            # 1 for -, + num commas
            curr, dest = s.split("-")
            nbors = [int(char) for char in dest.split(",")]
            nums[int(curr)].extend(nbors)
            for n in nbors:
                nums[int(n)].append(int(curr))
            num_edges +=  len(nbors)

corners = []
for key in nums:
    if len(nums[key]) == 2:
        corners.append(key)


n = math.sqrt(len(nums))
#print(n) 41
assert((n)*2*(n-1) == num_edges)
assert(len(corners) == 4)

#print(num_edges)
#print(corners)
path_len = int(math.sqrt(len(nums))) - 1

#start at rand corner, center is 2k away
start = corners[0]
print("Traversing bfs for:", start, "; span of:", path_len)
q = deque()
marked1 = set()
targets1 = set() #only track distances of n-1 away


q.append(start)
marked1.add(start)
for i in range(path_len):
    
    level = len(q)
    for _ in range(level):
        v = q.popleft()
        nbors = nums[v]
        for nbor in nbors:
            if nbor not in marked1:
                q.append(nbor)
                marked1.add(nbor)
            if nbor in corners:
                #print(nbor)
                span = nbor #only need one
    if (i ==  path_len - 1):
        targets1 = set(q)

print(targets1)


print("Traversing bfs for:", span, "; span of:", path_len)
q.clear()
marked2 = set()
targets2 = set()

q.append(span)
marked2.add(span)
for i in range(path_len):
    level = len(q)
    for _ in range(level):
        v = q.popleft()
   
        nbors = nums[v]
        for nbor in nbors:
            if nbor not in marked2:
                q.append(nbor)
                marked2.add(nbor)
            if nbor in corners:
                corners.remove(nbor)
    if i == path_len - 1:
        targets2 = set(q)

print(targets2)
center = targets1.intersection(targets2)
print(center)



        