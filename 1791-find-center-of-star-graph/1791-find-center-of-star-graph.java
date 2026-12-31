class Solution {
    public int findCenter(int[][] edges) {
        int centreNode = 0;
        for (int i = 0; i<2; i++){
            for (int j = 0; j<2; j++){
                if (edges[0][i] == edges[1][j])
                    centreNode = edges[0][i];
            }
        }
        return centreNode;
    }
}