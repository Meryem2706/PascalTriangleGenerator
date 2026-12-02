# Pascal's Triangle Generator

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Topic-Combinatorics-0969DA?style=for-the-badge)

A **Java** program that computes and renders a formatted 8-row **Pascal's Triangle**.

## Overview
- **Overflow-Safe Calculation:** Computes binomial coefficients inline (`val * (i - j) / (j + 1)`) in $O(1)$ space without factorials.
- **Pyramid Formatting:** Aligns spacing dynamically for clean console output.

## Run Locally
    javac PascalTriangleGenerator.java
    java PascalTriangleGenerator
