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
11    public int maximalRectangle(char[][] matrix) {
12        // this is the variation of mah:
13
14        int n = matrix.length;
15
16        int m = matrix[0].length;
17
18        int arr[] = new int[m];
19
20        int ans = Integer.MIN_VALUE;
21
22        for(int j=0;j<m;j++){
23            arr[j] = matrix[0][j] - '0';
24        }
25
26        ans = largestRectangleArea(arr);
27
28        System.out.println(ans);
29
30        for(int i=1;i<n;i++){
31            for(int j=0;j<m;j++){
32                if(matrix[i][j] == '1'){
33                    arr[j]++;
34                }
35                else{
36                    arr[j] = 0;
37                }
38            }
39            ans = Math.max(ans , largestRectangleArea(arr));
40        }
41        return ans;
42    }
43    public int largestRectangleArea(int[] heights) {
44        int n = heights.length;
45
46        int res = Integer.MIN_VALUE;
47
48        ArrayList<Integer> NSR = nsr(heights);
49
50        ArrayList<Integer> NSL = nsl(heights);
51
52
53        for(int i=0;i<n;i++){
54            int width = NSR.get(i) - NSL.get(i) -1;
55
56            res = Math.max(res , width * heights[i]);
57        }
58
59        return res;
60    }
61    public ArrayList<Integer> nsr(int [] arr){
62        Stack<Pair> st = new Stack<>();
63
64        ArrayList<Integer> res = new ArrayList<>();
65
66        for(int i=arr.length-1;i>=0;i--){
67            while(st.size() > 0 && st.peek().val >= arr[i]){
68                st.pop();
69            }
70
71            if(st.size() == 0) res.add(arr.length);
72            else res.add(st.peek().idx);
73
74            st.push(new Pair(arr[i] , i));
75        }
76
77        Collections.reverse(res);
78
79        return res;
80    }
81    public  ArrayList<Integer> nsl(int [] arr){
82        Stack<Pair> st = new Stack<>();
83
84        ArrayList<Integer> res = new ArrayList<>();
85
86        for(int i=0;i<arr.length;i++){
87            while(st.size() > 0 && st.peek().val >= arr[i]){
88                st.pop();
89            }
90
91            if(st.size() == 0) res.add(-1);
92            else res.add(st.peek().idx);
93
94            st.push(new Pair(arr[i] , i));
95        }
96
97        // Collections.reverse(res);
98
99        return res;
100    }
101}