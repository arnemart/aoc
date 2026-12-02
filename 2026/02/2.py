i=open("a").read()
def n(l,d=0,p="oygbvr"):
 for a in l:x=p.index(a)+1;d+=x;p=p[x:]+p[:x]
 print(d)
n(i)
n("".join(sorted(i,key="rvbgyo".index)))