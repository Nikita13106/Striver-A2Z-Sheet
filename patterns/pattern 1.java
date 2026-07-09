// *****
// *****
// *****
// *****
// *****

class Solution {
    public void pattern1(int n) {
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            System.out.print("*");  //remember to use print instead of println to avoid new line after each *
        }
        System.out.println();
      }
    }
}