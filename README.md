# N-Queens-Problem with genetic a Algorithm

A genetic algorithm in Java that solves the n-queens problem: place n queens on an n*n chessboard so that no two queens can attack each other. This project started as an exercise for my Operations-Research course. 
It uses an object-oriented design, so individual operators can be easily swapped out and compared with each other.

## Model

### Encoding

An individual is a vector of length n: x = (x₀, x₁, …, xₙ₋₁),   xᵢ ∈ {0, …, n−1}
xᵢ is the column of the queen in row i. This guarantees exactly one queen per row.
Decoding is trivial

### Fitness

The fitness is based on the number of pairs of queens that attack each other. Two queens in rows i and j collide if they are in the 
- **same column:** xᵢ = xⱼ
- **same diagonal:** |i − j| = |xᵢ − xⱼ|

The fitness is:

f(x) = M - C(x), M = n(n-1)/2 ,where C(x) is the number of collisions and M is the number of possible pairs

### Selection

`TournamentSelection`: two random individuals compete, the one with the higher fitness wins

### Crossover

`OnePointCrossover`: random cut point t ∈ {1, …, n−1}, values from t onward are swapped

### Mutation

`FlipMutation`: each position mutates with probability 1/n. Since the values are not bits, the new value is chosen from the other n - 1 columns. Therefore r is drawn uniformly from {0, …, n−2}. If r >= old, increase r by 1. 
Example with n = 4 and old value = 1:
r = 0, new value = 0
r = 1, new value = 2
r = 2, new value = 3

### Replacement

`GenerationalReplacement`: the children replace the entire parent generation

### Procedure

1. Create an initial population of p random individuals
2. For each generation (at most `maxit`):
   - p/2 times: select two parents, copy them, apply crossover and mutation
   - replace the population with the children
   - keep track of the best individual found so far
3. Stop as soon as a solution without collisions is found or `maxit` is reached

### Results

A possible solution for n = 8:

```
0 0 0 0 0 1 0 0 
0 0 1 0 0 0 0 0 
0 0 0 0 0 0 1 0 
0 1 0 0 0 0 0 0 
0 0 0 1 0 0 0 0 
0 0 0 0 0 0 0 1 
1 0 0 0 0 0 0 0 
0 0 0 0 1 0 0 0 
```

Fitness: 28 (max Fitness score so the soultion is valid)

Thanks to the interface-based design, further operators can be added without changing the algorithm itself. Possible extension include

**Selection**
- Roulette-wheel selection
- Random selection

**Replacement**
- Incremental replacement
- Tournament-based replacement
- Elitism



