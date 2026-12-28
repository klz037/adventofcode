from collections import deque

#parse input
with open("day5-input.txt") as file:
    lines = file.read().replace("[", "").replace("]", "").split()


#bfs graph to check all combinations
def reachable_numbers():
    visited = set()
    queue = deque()
    max_steps = 3

    queue.append(0)
    visited.add(0)

    for transition in range(3): 
        curr_gen = len(queue)
        #print(curr_gen)
        for _ in range(curr_gen):
            curr_node = queue.popleft()
            #sum += curr_node
            # neighbors are all ops in lines
            for op in lines:
                next_state = apply_op(curr_node, op)
                if (next_state is not None and next_state not in visited):
                    visited.add(next_state)
                    queue.append(next_state)

    return sum(visited)
            

def apply_op(curr, op):
    if op == "bksp":
        return curr // 10
    elif op == "oct":
        return to_oct(curr)
    elif "->" in op: #perrin's two way algorithm 
        #print(curr, op)
        return int(str(curr).replace(op[0], op[3]))
    elif op[0] == "*":
        return curr * int(op[1])
    elif op[0] == "/":
        return curr // int(op[1])
    else: # just the int
        return curr*10 + int(op[0])


def to_oct(num):
    res = 0
    place = 1
    while (num > 0):
        digit = num & 7 #num % 8
        res += digit * place
        place *= 10
        num >>= 3 #signed bitshift
    return res


res = reachable_numbers()
print(res)

