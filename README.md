
# AverageTempApp

A Java console application that calculates average temperatures and counts how many days exceed that average.

## Features

- Select temperature unit (Celsius or Fahrenheit)
- Input temperature readings for multiple days
- Calculate average temperature across all days
- Count and display days above average
- Convert temperature values and statistics between units
- UTF-8 support for temperature symbols (°C, °F)

## Usage

Run the program and follow the prompts:

1. Select temperature unit (C or F)
2. Enter the number of days
3. Input temperature for each day
4. View statistics (average, days above average)
5. Optionally convert all values to the other temperature scale

## Example

```
Enter temperature unit (C for Celsius, F for Fahrenheit): C
Enter the number of days: 3
Enter the temperature for each of the 3 days (in °C):
Day 1 temperature: 20
Day 2 temperature: 25
Day 3 temperature: 22

==================================================
Temperature values: [20.0, 25.0, 22.0]
Average temperature: 22.33°C
Number of days above average: 1
==================================================
```

## Requirements

- Java 12 or higher (uses switch expressions and text blocks)

