## 6.100A PSet 1: Part C
## Name:
## Time Spent:
## Collaborators:

##############################################
## Get user input for initial_deposit below ##
##############################################

initial_deposit = float(input("Enter the initial deposit: "))

#########################################################################
## Initialize other variables you need (if any) for your program below ##
#########################################################################

cost_of_dream_home = 800000
portion_down_payment = 0.25
down_payment = cost_of_dream_home * portion_down_payment
months = 36

##################################################################################################
## Determine the lowest rate of return needed to get the down payment for your dream home below ##
##################################################################################################

if initial_deposit >= down_payment - 100:
    r = 0.0

elif initial_deposit * (1 + 1/12) ** months < down_payment - 100: # 1/12 is high/12
    r = None

else:
    low = 0.0
    high = 1.0
    r = (low + high) / 2.0
    amount_saved = initial_deposit * (1 + r/12) ** months
    steps = 1
    while abs(down_payment - amount_saved) >= 100:
        if amount_saved < down_payment:
            low = r
        else:
            high = r

        r = (low + high) / 2.0
        amount_saved = initial_deposit * (1 + r/12) ** months
        steps += 1

print("Best savings rate:", r, "[or very close to this number]")
print("Number of steps:", steps, "[or very close to this number]")