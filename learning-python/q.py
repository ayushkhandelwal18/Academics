import matplotlib as plt


file1='''This is the first file.
It contains multiple lines of text.
The word we are searching for is 'Python'.
Python is popular.
'''

file2='''Here is the second file.
This file also has the word Python.
Searching Python is fun.
Python appears again.'''


'''
f1=open("file1.txt","w")
f1.write(file1)

f2=open("file2.txt","w")
f2.write(file2)'''

f1=open("file1.txt","r")
data1=f1.read()

f2=open("file2.txt","r")
data2=f2.read()

print("Python" in data1)

print("Python" in data2)




