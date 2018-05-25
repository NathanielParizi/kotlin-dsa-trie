# Tries in Kotlin

Share one node per distinct prefix of UTF-16 units. A terminal flag separates complete words from intermediate prefixes.

## Big O complexity

Expected O(L+1) time for L input units. Total space is O(P+1) for P distinct nonempty prefixes.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
true
```
