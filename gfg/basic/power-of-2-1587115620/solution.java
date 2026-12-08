// class Solution {
//   public boolean isPowerofTwo(int n) {
//     // code here
//     if (n <= 0)
//       return false;
//     while (n > 1) {
//       if (n % 2 != 0) {
//         return false;
//       }
//       n = n / 2;
//     }
//     return false;
//   }
// }

class Solution {
    public boolean isPowerofTwo(int n) {
        // 1. Handle non-positive numbers
        if (n <= 0) {
            return false;
        }

        // 2. Repeatedly divide by 2 if even
        while (n > 1) {
            if (n % 2 != 0) {
                return false; // Odd number greater than 1 is not a power of two
            }
            n = n / 2;
        }

        // 3. If we reduced it to 1, it is a power of two
        return true;
    }
}   