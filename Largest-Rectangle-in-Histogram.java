1class Pair{
2    int val;
3    int idx;
4
5    public Pair(int val , int idx){
6        this.val = val;
7        this.idx = idx;
8    }
9}
10class Solution {
11    public int largestRectangleArea(int[] heights) {
12        // after a long time im solving this 
13        // in this q we are findign the nsl and nsr 
14
15        // [2,1,5,6,2,3]
16        // nsl : []
17        // nsr : []
18
19        int n = heights.length;
20
21        int res = Integer.MIN_VALUE;
22
23        ArrayList<Integer> NSR = nsr(heights);
24
25        ArrayList<Integer> NSL = nsl(heights);
26
27
28        for(int i=0;i<n;i++){
29            int width = NSR.get(i) - NSL.get(i) -1;
30
31            res = Math.max(res , width * heights[i]);
32        }
33
34        return res;
35    }
36    public ArrayList<Integer> nsr(int [] arr){
37        Stack<Pair> st = new Stack<>();
38
39        ArrayList<Integer> res = new ArrayList<>();
40
41        for(int i=arr.length-1;i>=0;i--){
42            while(st.size() > 0 && st.peek().val >= arr[i]){
43                st.pop();
44            }
45
46            if(st.size() == 0) res.add(arr.length);
47            else res.add(st.peek().idx);
48
49            st.push(new Pair(arr[i] , i));
50        }
51
52        Collections.reverse(res);
53
54        return res;
55    }
56    public  ArrayList<Integer> nsl(int [] arr){
57        Stack<Pair> st = new Stack<>();
58
59        ArrayList<Integer> res = new ArrayList<>();
60
61        for(int i=0;i<arr.length;i++){
62            while(st.size() > 0 && st.peek().val >= arr[i]){
63                st.pop();
64            }
65
66            if(st.size() == 0) res.add(-1);
67            else res.add(st.peek().idx);
68
69            st.push(new Pair(arr[i] , i));
70        }
71
72        // Collections.reverse(res);
73
74        return res;
75    }
76}