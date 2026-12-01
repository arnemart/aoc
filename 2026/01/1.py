l={}
for n in[int(n)for n in open("a")]:l[n]=l.get(n,0)+1
m=[k for k,_ in sorted(l.items(),key=lambda t:t[1])]
print(m[-3]*m[-2]*m[-1],m[0]*m[1]*m[2])
