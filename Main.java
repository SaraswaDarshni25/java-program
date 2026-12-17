class Main {
    public static void main(String[] args) {
        int[][] a = {{2, 3}, {1, 4}};
        int n = a.length;
        int d = a[0][0]*a[1][1] - a[0][1]*a[1][0];
        if(d == 0) {
            System.out.println("Inverse not possible");
        }
        else {
            int[][] b = {
                {a[1][1], -a[0][1]},
                {-a[1][0], a[0][0]}
            };
            for(int i=0; i<n; i++) {
                for(int j=0; j<a[0].length; j++) {
                    System.out.print((double)b[i][j]/d + " ");
                }
                System.out.println();
            }
        }
    }
}