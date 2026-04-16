## A. Calculating Factorial  
Question 1: Base case in Divide and Conquer algorithm  
  
The code structure differences between if and else conditions:  
java
if (n==1) {
    return 1;  // Base case: stops recursion when n reaches 1
} else {
    return n * factorialDC(n-1);  // Recursive case: breaks problem into smaller subproblems
}

- if condition (base case): Contains the simplest, smallest subproblem that can be solved directly without further recursion. When n=1, factorial is 1.

- else condition (recursive case): Divides the original problem (n!) into a smaller subproblem ((n-1)!) and combines the result (multiplies n with result of subproblem).

Question 2: Alternative loop in factorialBF() method

Yes, we can use other loop types such as while loop or do-while loop.

Example with while loop:

java
int factorialBF(int n) {
    int facto = 1;
    int i = 1;
    while (i <= n) {
        facto = facto * i;
        i++;
    }
    return facto;
}
Example with do-while loop:

java
int factorialBF(int n) {
    int facto = 1;
    int i = 1;
    do {
        facto = facto * i;
        i++;
    } while (i <= n);
    return facto;
}
Question 3: Difference between two multiplication statements
Answer:

java
// Statement 1 (iterative - BF)
facto = facto * i;

// Statement 2 (recursive - DC)
int facto = n * factorialDC(n-1);
Explanation:

- facto = facto * i;: Used in Brute Force approach. Performs iterative multiplication where the current result (facto) is multiplied by the next integer (i). This is a sequential, step-by-step process.

- int facto = n * factorialDC(n-1);: Used in Divide and Conquer approach. This is a recursive call that:

Divides the problem by calling itself with (n-1)
Waits for the result of factorialDC(n-1)
Multiplies n with that result (combine stage)
Creates a new variable facto in each recursive call

Question 4: Conclusion on factorialBF() and factorialDC()
Answer:

- factorialBF(): Uses iterative approach (loop) to multiply numbers sequentially from 1 to n. It's straightforward, easy to understand, and uses iteration without function call overhead.

- factorialDC(): Uses recursive divide and conquer approach, breaking the problem into smaller subproblems (n-1)! until reaching the base case (n=1), then combines results by multiplying. It demonstrates the divide-conquer-combine paradigm but may cause stack overflow for large n.

## B. Calculating Exponentiation
Question 1: Differences between powerBF() and powerDC()  

- powerBF() is simpler and easier to understand, but less efficient for large exponents due to its linear complexity of O(n).  

- powerDC() is more complex to implement but much more efficient with a complexity of O(log n), making it well-suited for calculations with large values.  


Question 2: Combine stage in powerDC()
Yes, the combine stage exists in the following part:

java
if (n%2==0) { // if exponent is even
    return (powerDC(baseNumber, n/2) * powerDC(baseNumber, n/2));
} else { // if exponent is odd
    return (baseNumber * powerDC(baseNumber, n/2) * powerDC(baseNumber, n/2));
}
 The multiplication of results from recursive calls represents the combine stage, where solutions from subproblems are merged to form the final solution.  

Question 3: Relevance of parameters in powerBF()

Yes, it is still relevant to have parameters, but the method can also be implemented without parameters.
Without parameters:

java
int powerBF() {
    int result = 1;
    for(int i = 0; i < this.exponent; i++) {
        result = result * this.baseNumber;
    }
    return result;
}

- With parameters: More flexible, can calculate power for any numbers without changing object state

- Without parameters: Uses object's attributes, more object-oriented but less flexible

- Both approaches are valid depending on design requirements

Question 4: Summary of powerBF() and powerDC()


- powerBF(): Works by repeatedly multiplying the base number with itself as many times as the exponent value using a loop. It's a straightforward, iterative approach that's easy to understand but less efficient for large exponents.

- powerDC(): Works by recursively dividing the exponent by 2 until reaching the base case (exponent=1), then combines results. It's more efficient (O(log n)) and demonstrates the divide-and-conquer paradigm by handling even and odd exponents differently.

## C.Calculating Array Sum
Question 1: Why is mid variable needed in totalDC()?

The mid variable is needed to divide the array into two equal (or nearly equal) halves. It serves as the dividing point:
- Left half: from index l to mid
- Right half: from index mid+1 to r
- This division enables the divide-and-conquer approach by breaking a large problem into smaller, manageable subproblems.

Question 2: Explanation of statements in totalDC()

java
int lsum = totalDC(arr, l, mid);        // Conquer left half
int rsum = totalDC(arr, mid+1, r);      // Conquer right half

- First statement (lsum): Recursively calculates the sum of elements in the left half of the array (from index l to mid)  
- Second statement (rsum): Recursively calculates the sum of elements in the right half of the array (from index mid+1 to r)  
- Both represent the "conquer" stage where each subproblem is solved independently  

Question 3: Why sum lsum and rsum?
java
return lsum + rsum;

- This represents the combine stage of divide and conquer. After solving the left and right subproblems independently, their results must be merged to form the solution to the original problem. The total sum of the entire array is the sum of the left half sum and the right half sum.

Question 4: Base case of totalDC()

java
if (l == r) {
    return arr[l];
}

- The base case occurs when the left index equals the right index, meaning the subarray contains only one element. In this case, the sum is simply that element itself, and no further recursion is needed.

Question 5: Conclusion on how totalDC() works

 The totalDC() method implements the divide-and-conquer paradigm in three stages:
- Divide: Split the array into two halves using the mid index
- Conquer: Recursively solve each half (left and right) independently
- Combine: Add the results from both halves to get the total sum

This approach demonstrates how complex problems can be broken down into smaller identical subproblems until reaching a trivial base case, then combine solutions to solve the original problem.

