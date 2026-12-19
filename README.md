# BridgeLabz –  Capgemini (CG) Training
## Day 1 – Programming Exercises

---

# Problem 1: Annual Personal Income Tax – Progressive Slab Calculator

### Scenario
At Summit Advisory, a tax consultant calculates annual income tax liabilities for salaried individuals based on a progressive taxation system. The applicable tax rates are divided into four income slabs, with an additional 4% Health and Education Cess levied on the calculated base tax.

The objective is to calculate the base tax, applicable cess, total tax liability, and net annual take-home income for an individual earning **₹14,00,000.00**.

### Tax Slab Structure

| Annual Taxable Income | Tax Rate |
|---|---:|
| ₹0 – ₹3,00,000 | 0% |
| ₹3,00,001 – ₹7,00,000 | 5% |
| ₹7,00,001 – ₹12,00,000 | 10% |
| Above ₹12,00,000 | 15% |

**Additional Tax:** A 4% Health and Education Cess is applicable on the total calculated base tax.

### Problem Requirements
1. Calculate the tax applicable to each income slab independently.
2. Compute the total base tax by summing the tax from all applicable slabs.
3. Calculate 4% cess on the base tax.
4. Determine the total annual tax liability.
5. Calculate the net take-home income after deducting the total tax.

### Sample Input
```text
Annual Taxable Income: 1400000.00
```

### Expected Output
```text
Base Tax        : Rs 100000.00
Cess (4%)       : Rs 4000.00
Total Tax       : Rs 104000.00
Net Take-Home   : Rs 1296000.00
```

---

# Problem 2: Freight Cargo – Multi-Zone Distance and Hazard Tariff Calculator

### Scenario
At Continental Haulage, the logistics department calculates freight charges based on the shipment's destination zone, total weight, cargo classification, and delivery priority.

Each geographical zone has a predefined transportation rate per kilogram. Additional charges are applied for heavy shipments and hazardous materials. Priority overnight deliveries incur an additional multiplier on the combined freight cost.

Calculate the final freight charge for a **60 kg hazardous shipment destined for Zone E with priority overnight delivery**.

### Zone-Wise Transportation Rates

| Destination Zone | Rate per Kg |
|---|---:|
| North (N) | ₹12 |
| South (S) | ₹15 |
| East (E) | ₹18 |
| West (W) | ₹14 |

### Tariff Calculation Rules
1. **Base Freight Charge:** Multiply the shipment weight by the applicable zone rate.
2. **Heavy-Load Surcharge:** Add 10% of the base freight charge if the shipment weighs more than 50 kg.
3. **Hazardous Cargo Surcharge:** Add a fixed safety escort fee of ₹500 if the shipment contains hazardous materials.
4. **Priority Delivery Charge:** Apply a multiplier of 1.25 to the combined amount if overnight priority delivery is selected.

### Problem Requirements
1. Accept the destination zone, shipment weight, hazardous cargo status, and priority delivery status.
2. Determine the applicable zone-wise transportation rate.
3. Calculate the base freight charge.
4. Apply the heavy-load and hazardous cargo surcharges wherever applicable.
5. Calculate the final freight amount after applying the priority multiplier, if selected.

### Sample Input
```text
Zone: E
Weight: 60
Hazardous: true
Priority: true
```

### Expected Output
```text
Zone Base Charge   : Rs 1080.00
Heavy Fee (10%)    : Rs 108.00
Hazard Escort Fee  : Rs 500.00
Priority Total     : Rs 2110.00
```

---

# Problem 3: Calendar – Next-Day Date Rollover Calculator

### Scenario
At Meridian Bank, the operations department verifies calendar dates before scheduling automated reminder notifications and official correspondence.

The system must determine the exact next calendar date from a given date while accounting for varying month lengths, leap years, and year transitions.

For example, when the given date is **28-02-2024**, the next calendar date should correctly be calculated as **29-02-2024**, since 2024 is a leap year.

### Calendar Calculation Rules

1. **31-Day Months:** January, March, May, July, August, October, and December.
2. **30-Day Months:** April, June, September, and November.
3. **February:** Contains 28 days in a normal year and 29 days in a leap year.
4. **Leap Year Conditions:**
   - A year divisible by 400 is a leap year.
   - A year divisible by 100 but not by 400 is not a leap year.
   - A year divisible by 4 but not by 100 is a leap year.
5. **Month Rollover:** The date changes to the first day of the next month when the last day of a month is reached.
6. **Year Rollover:** December 31 transitions to January 1 of the following year.

### Problem Requirements
1. Accept a valid date consisting of day, month, and year.
2. Determine whether the given year is a leap year.
3. Identify the total number of days in the specified month.
4. Calculate the next calendar date.
5. Handle month and year transitions correctly.

### Sample Input
```text
Day: 28
Month: 2
Year: 2024
```

### Expected Output
```text
Next Date: 29-02-2024
```

---

# Problem 4: Clock Angle – Hour and Minute Hand Calculator

### Scenario
At Heritage Clockmakers, technicians verify the accuracy of analog clocks by calculating the smaller angle between the hour and minute hands at a given time.

Since both clock hands move continuously, the calculation must account for the movement of the hour hand between hour markers as well as the position of the minute hand.

For example, at **3:30**, the smaller angle between the two hands is **75 degrees**.

### Clock Hand Movement Rules

1. **Minute Hand:** Moves 6 degrees per minute.
2. **Hour Hand:** Moves 30 degrees per hour and an additional 0.5 degrees per minute.

### Angle Calculation

**Hour Hand Position:**

```text
Hour Angle = (Hour % 12) * 30 + Minute * 0.5
```

**Minute Hand Position:**

```text
Minute Angle = Minute * 6
```

**Smaller Angle:**

```text
Angle Difference = |Hour Angle - Minute Angle|

If Angle Difference > 180:
    Smaller Angle = 360 - Angle Difference
Otherwise:
    Smaller Angle = Angle Difference
```

The final result must always be between 0 and 180 degrees.

### Problem Requirements
1. Accept the hour and minute as input.
2. Calculate the current position of the hour hand.
3. Calculate the current position of the minute hand.
4. Determine the absolute angular difference between the two hands.
5. Calculate and display the smaller angle between the hands.

### Sample Input
```text
Hour: 3
Minute: 30
```

### Expected Output
```text
Smaller Hand Angle at 3:30: 75.0 degrees
```

---

**End of Day 1 – Programming Exercises**

**Training Focus:** Conditional Statements, Arithmetic Operations, Progressive Calculations, Boolean Conditions, Leap Year Logic, and Mathematical Problem Solving.
