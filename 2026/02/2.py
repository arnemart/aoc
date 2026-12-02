i=open("a").read()
def n(l,d=0,p="oygbvr"):
 for a in l:x=p.index(a);d+=x+1;p=p[x+1:]+p[:x+1]
 print(d)
n(i)
n("".join(sorted(i,key="rvbgyo".index)))