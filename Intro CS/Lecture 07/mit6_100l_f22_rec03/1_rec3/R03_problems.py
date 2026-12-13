# Problem 1 - Bisection Search Practise
# Write a program using bisection search to find the forth root of a number inputted by the 
# user. Print the forth root calculated with max error of 0.01. 

# x = float(input("Using bisection search calculate the forth root of: " ))
# epsilon = 0.01
# if x >= 1.0:
#     low = 0.0
#     high = x
# else:
#     low = x
#     high = 1.0
# ans_guesses = 0
# ans = (low + high) / 2.0
# while abs(ans**4 - x) >= epsilon:
#     ans_pow4 = ans**4
#     if ans_pow4 < x:
#         low = ans
#     elif ans_pow4 > x:
#         high = ans
#     ans = (low + high) / 2.0
#     ans_guesses += 1
# print(ans_guesses, "guesses")
# print(ans, "is close to forth root of", x)



# Problem 2 - Functions 
# Write a Python function to check whether a number falls in a given range. 

# def in_range(n, a, z):
#     """Chech if number n found in range from a to z"""
#     if n in range(a, z + 1):
#         return True
#     return False
# print(in_range(5,6,10))


# Problem 3 - Functions 
# Write a Python function to check whether a number is perfect or not.
# (In number theory, a perfect number is a positive integer that is equal 
# to the sum of its proper positive divisors, excluding the number itself).

# def is_perfect(n):
#     """Check number n if perfect or not, according to number theory"""
#     if n <= 0:
#         return False
#     sum = 0
#     for i in range(1, n//2 + 1):
#         if n % i == 0:
#             sum += i
#     if n == sum:
#         return True
#     return False
# print(is_perfect(6))



# Problem 4 - Approximation Algorithm (see Lecture 5 slides for similar problem)
# Write an approximation algorithm to calculate the forth root of some 
# number inputted by the user. 
# Print the result and the number of iterations required to reach that result. 
# The program should not accept negative numbers. Initial parameters epsilon 
# (i.e. accuracy), initial guess, increment and num_guesses are defined below.

# example initial parameters
# x = -1.0
# while x < 0:
#     x = float(input("Enter a non-negative number: "))
# epsilon = 0.01
# ans = 0.0
# increment = 0.001
# num_guesses = 0
# while abs(ans**4 - x) >= epsilon and ans**4 <= x:
#     ans += increment
#     num_guesses += 1
# print(num_guesses, "guesses")
# if abs(ans**4 - x) < epsilon:
#     print(ans, "is close to forth root of", x)
# else:
#     print("Forth root of", x, "not found")