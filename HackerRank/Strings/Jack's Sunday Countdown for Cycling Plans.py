a = input().lower().strip()
d = int(input())
b = {'mon':1,'tue':2,'wed':3,'thu':4,'fri':5,'sat':6,'sun':7}
c = b[a]

if c == 7:
    print(d // 7)
else:
    h = 7 - c
    if d < h:
        print(0)
    else:
        print(1 + (d - h) // 7)
