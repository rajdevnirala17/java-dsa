# Java DSA Journal

## Day 1 - 26 Nov 2026
**Topics:** JDK + VS Code setup, Git/GitHub setup, Scanner input, if/else
- **Problems solved:** Hello DSA, Sum of two numbers, Even/Odd
- **What I learned:**
- println takes one argument; use + to join strings
- Scanner should be closed (or used with try-with-resources)
- Fixed a Git merge conflict with unrelated histories
- found a solution that to find Even Odd the number must be a natural number
- **Tomorrow:** Largest of three, loops (sum of N, factorial, table)

## Day 2 - 27 Nov 2026
**Topics:** Conditions, for loops, integer overflow, number problems
**Problems solved:** Even/Odd (rewritten from memory), Largest of three, Sum of 1 to N (loop and formula), Multiplication table
**What I learned:**
- Ties break `>` comparisons: `5 5 3` gave a wrong answer until I switched to `>=`
- Use `long` for sums and loop counters when values can get big
- The loop version of the sum is O(n), the formula is O(1)
- Always test edge cases: ties, 0, negatives
- Format Document in VS Code and the Scanner resource leak warning
**Tomorrow:** Factorial (overflow at 21!), count digits, reverse a number

## Day 3 - 28 Nov 2026
**Topics:** Factorial, overflow limits, guarding invalid input
**Problems solved:** Factorial of N
**What I learned:**
- Do the problem by hand first, then spot the pattern: a running result plus a loop
- Factorial starts at 1 (not 0) and uses `*` instead of `+`
- 20! is the largest factorial that fits in a `long`; 21! overflows, so I added a guard
- Handled edge cases: 0! = 1 and negative input
- **Tomorrow:** Count digits, reverse a number, palindrome, prime check

## Day 4 - 29-11-26
**Topics:** while loops, digit extraction with % and /, early exit with break
**Problems solved:** Count digits, Reverse a number, Palindrome number
**What I learned:**
- `n % 10` gives the last digit and `n / 10` removes it
- Reversing builds a running result: `reversed = reversed * 10 + last`
- The loop destroys `n`, so save a copy (`original`) before comparing for a palindrome
- Use `long` for reversed numbers to avoid overflow
- **Tomorrow:** Arrays basics, then Fibonacci or GCD

## Day 5 - 03-12-2026 (resumed after a 3-day break)
**Topics:** Prime check (both versions), arrays, array input and output, sum and average
**Problems solved:** Prime check (O(n) and O(sqrt(n))), Read and print array, Sum and average of array
**What I learned:**
- Looping to `i <= num` marks every number as not prime, because `num % num == 0`; the loop must stop before `num`
- Testing divisors only while `i * i <= num` cuts the work from O(n) to O(sqrt(n))
- Array indexes run from 0 to `length - 1`; going past that throws `ArrayIndexOutOfBoundsException`
- Guard the array size first, because a negative size crashes the program
- `sum / n` with two ints drops the decimal part; cast with `(double) sum / n`
- **Tomorrow:** Largest and smallest in an array, count even/odd, linear search

## Day 6 - 05-12-26
**DSA (Java):** Sum and average (rewritten from memory), largest and smallest, count even and odd, linear search
**AI/ML:** Pandas diagnostic: loaded the Titanic CSV and inspected it (head, shape, info, describe)
**What I learned:**
- Create arrays with `new int[n]`, and wrap `(i + 1)` in parentheses when joining it into text
- Start `max` and `min` from `arr[0]`, not `0`, so all-negative arrays work
- `else if` is safe for min/max because `min` is never above `max`
- Linear search: `index = -1` until found, then `break`. Check `-1` to print "not found"
- Pandas: load with `pd.read_csv`; `shape` is an attribute (no parentheses); methods like `describe()` need parentheses
- In a plain `.py` script, results need `print()` and charts need `plt.show()`
- Kept a `gaps.md` file of things I forgot, so I can revise them
- **Tomorrow:** Count missing values per column (task 3), then fill them (task 4); DSA: reverse an array and count frequency

## Day 7 - 12-11-2026
**DSA:** Reverse an array (print backwards, and in place with two pointers and a temp variable). Learned: a variable only exists inside its `{ }` block, and the swap needs a third variable.