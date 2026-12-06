class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (var e : degree.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }

        // Iterative Hierholzer (recursion can overflow at 1e5 edges)
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> next = graph.get(node);
            if (next != null && !next.isEmpty()) {
                stack.push(next.pop());   // use the edge
            } else {
                path.add(stack.pop());    // stuck → add in post-order
            }
        }
        Collections.reverse(path);

        int[][] res = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            res[i] = new int[]{path.get(i), path.get(i + 1)};
        }
        return res;
    }
}