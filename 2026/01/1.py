s=[*map(int,open("a"))]
d,e,f,*_,a,b,c=[v for _,v in sorted([(s.count(n),n)for n in set(s)])]
print(a*b*c,d*e*f)
