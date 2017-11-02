# Sliding window in Java

**Fixed-size window.** Find the largest sum of exactly three consecutive values in `[2, 1, 5, 1, 3, 2]`. Each slide subtracts the outgoing value and adds the incoming one. The winning window is `[5, 1, 3]`, with sum `9`. The method takes O(n) time and O(1) extra space.

**Variable-size window.** Find the longest substring without repeated Unicode code points. In `abba`, the second `b` moves the left boundary past the first `b`. The final `a` previously occurred outside the current window, so the boundary stays put. The longest length is `2`. Tracking the last position of each code point takes expected O(n) time and O(d) extra space for d distinct code points.

## Run

```sh
javac SlidingWindow.java
java SlidingWindow
```

The examples print `9` and `2`.
