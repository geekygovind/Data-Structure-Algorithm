/* Structure of a node in linked list
class Node
{
   int data;
   Node right,down;

   Node(int data){
       this.data = data;
       right = null;
       down = null;
   }
}
*/

class Solution {
    public Node linkMatrix(int arr[][]) {
        // code here
        int n = arr.length;
        Node[][] mat = new Node[n][n];
        
        for(int i = 0; i < n; i++){
            for(int j=0; j < n; j++){
                mat[i][j] = new Node(arr[i][j]);
            }
        }
        
        for(int i =0; i < n; i++){
            for(int j = 0; j <n; j++){
                if(i < n-1) mat[i][j].down = mat[i+1][j];
                if(j < n-1) mat[i][j].right = mat[i][j+1];
            }
        }
        return mat[0][0];
    }
}
