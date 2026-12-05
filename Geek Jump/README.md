<div align="center">

# Geek Jump

![Platform](https://img.shields.io/badge/Platform-GeeksForGeeks-2f8d46?style=flat-square&logo=geeksforgeeks&logoColor=white) ![Language](https://img.shields.io/badge/Language-Java-58a6ff?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Medium-d29922?style=flat-square) ![Status](https://img.shields.io/badge/Status-Accepted-2ea043?style=flat-square&logo=checkmarx&logoColor=white)

</div>

---

## 📊 Details

| Attribute | Value |
|-----------|-------|
| Difficulty    | Medium  |
| Accuracy      | 49.55%    |
| Submissions   | 243K+ |
| Points        | 4      |
| Average Time  | 15m |
| Language      | Java    |
| Link          | [View on GFG](https://www.geeksforgeeks.org/problems/geek-jump/1) |

## 📝 Problem Description

Given an integer array height[] where height[i] represents the height of the i-th stair, a frog starts from the first stair and wants to reach the last stair. From any stair i, the frog has two options: it can either jump to the (i+1)th stair or the (i+2)th stair. The cost of a jump is the absolute difference in height between the two stairs. Determine the minimum total cost required for the frog to reach the last stair.

### 🔢 Examples

**Input:**
```
 heights[] = [20, 30, 40, 20] 
```
**Output:**
```
 20 
```
**Explanation:**
 Minimum cost is incurred when the frog jumps from stair 0 to 1 then 1 to 3: jump from stair 0 to 1: cost = |30 - 20| = 10 jump from stair 1 to 3: cost = |20 - 30| = 10 Total Cost = 10 + 10 = 20 
**Input:**
```
 heights[] = [30, 20, 50, 10, 40] 
```
**Output:**
```
 30 
```
**Explanation:**
 Minimum cost will be incurred when frog jumps from stair 0 to 2 then 2 to 4: jump from stair 0 to 2: cost = |50 - 30| = 20 jump from stair 2 to 4: cost = |40 - 50| = 10 Total Cost = 20 + 10 = 30

### 📌 Constraints

```
1 ≤ height.size() ≤ 105 0 ≤ height[i] ≤ 104
```

---

## ✅ Solution

> 📄 See full solution: [Geek Jump.java](./Geek Jump.java)

```java
// Solution is in Geek Jump.java
```

---

<div align="center">
<sub>Auto-pushed by <a href="https://github.com/sidharth756/GFG-Hub"><strong>GFGHub</strong></a> &nbsp;·&nbsp; Made by <a href="https://github.com/sidharth756">sidharth756</a> &nbsp;|&nbsp; Sat, 05 Dec 2026 06:53:27 GMT</sub>
</div>