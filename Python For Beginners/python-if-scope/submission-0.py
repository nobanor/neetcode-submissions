def pay_bill(balance: int, bill: int) -> int:
    
    if balance < 0 or bill < 0:
        raise ValueError("Balance and bill must be non-negative")

    if balance < bill:
        #print(f"Insufficient funds: {balance} < {bill}")
        return balance

    #print(f"Original balance: {balance}")
    #print(f"Bill due: {bill}")

    balance -= bill

    #print(f"New balance: {balance}")

    return balance


# do not modify below this line
print(pay_bill(100, 50))
print(pay_bill(100, 100))
print(pay_bill(100, 150))
