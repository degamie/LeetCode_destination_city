class Solution {
  //New Approach
  //T(C(N)==O(N**2) and S(C(N)==O(N)) as it requires dynamic space alloc iteratively 
    public String destCity(List<List<String>> paths) {//destCity Method Declare
        HashSet<String> set = new HashSet<>();//HashSet Declare
  //base Cond
        for(List<String> path : paths) {//path's Iteration
            set.add(path.get(0));//set's Element Insertion
        }
//1
        for(List<String> path : paths) {////path's Next City wise Iteration 
            if(!set.contains(path.get(1))) {//Checking Existing City
                return path.get(1);//printing Destination
            }
        }

        return "";//Printing null
    }
}
//Old approach
// class Solution {
//     public String destCity(List<List<String>> paths) {
//         int n=paths.Length;
//         Queue<String,String>out=new Queue<>();
//         for(int i=0;i<n;i++){
//             if(path[i] >path[j] && (path[i]==path[j] || path[j]==path[j+(n-1)])){
//                 out[i].remove()+=path[j];
//             }
//         }return out;
//     }
// }
