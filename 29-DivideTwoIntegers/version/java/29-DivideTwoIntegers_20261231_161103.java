// Last updated: 12/31/2026, 4:11:03 PM
1class Solution {
2    public int divide(int dividend, int divisor) {
3
4        if (dividend == Integer.MIN_VALUE && divisor == -1) {
5            return Integer.MAX_VALUE;
6        }
7
8        boolean negative = (dividend < 0) ^ (divisor < 0);
9        long dvd = Math.abs((long) dividend);
10        long dvs = Math.abs((long) divisor);
11
12        long quotient = 0;
13
14        while (dvd >= dvs) {
15            long temp = dvs;
16            long multiple = 1;
17
18            while ((temp << 1) <= dvd) {
19                temp <<= 1;
20                multiple <<= 1;
21            }
22
23            dvd -= temp;
24            quotient += multiple;
25        }
26
27        if (negative) {
28            quotient = -quotient;
29        }
30
31        return (int) quotient;
32    }
33}