def part_a(yearly_salary, portion_saved, cost_of_dream_home):
	#########################################################################
	
	portion_down_payment = 0.25
	down_payment = cost_of_dream_home * portion_down_payment
	amount_saved = 0
	r = 0.05
	monthly_salary = yearly_salary / 12
	monthly_portion_saved = monthly_salary * portion_saved
	months = 0
	
	###############################################################################################
	## Determine how many months it would take to get the down payment for your dream home below ## 
	###############################################################################################
	
	while amount_saved < down_payment:
	    months += 1
	    amount_saved += amount_saved * (r / 12)
	    amount_saved += monthly_portion_saved
	print("Number of months:", months)
	return months