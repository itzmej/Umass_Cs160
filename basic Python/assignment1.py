

def is_prime(num):
    if num <= 1:
        return False
    for i in range(2, num):
        if  num % i == 0:
            return False
    else:
        return True

#task2
def are_relatively_prime(num1, num2):
    while num2 > 0:
       y = num1 % num2
       num1 = num2
       num2 = y
       gcd = num1
    if gcd == 1:
        return True
    else:
        return False
    

  #task3  
def primes(num):
    list_prime = []
    for i in range(2,num+1):
        if is_prime(i):
            list_prime.append(i)
    return list_prime


#task4
def prime_decomposition(num):
    prime_decom = []
    n = 2 
    while n <= num:
        if num % n == 0:
            prime_decom.append(n)
            num = num // n 
        else:
            n+=1
    return prime_decom