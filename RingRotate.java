import java.util.*;

class RingRotate {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }
        int sno = sc.nextInt();
        int rno = sc.nextInt();
        
        
        int r1 = sno - 1, c1 = sno - 1;
        int r2 = n - sno, c2 = m - sno;
        
        
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = r1; i <= r2; i++) list.add(arr[i][c1]);
        for (int j = c1 + 1; j<= c2; j++) list.add(arr[r2][j]);
        for (int i = r2 - 1; i >= r1; i--) list.add(arr[i][c2]);
        for (int j = c2 - 1; j > c1; j--) list.add(arr[r1][j]);
        int len = list.size();
        rno = ((rno % len) + len) % len;
        
        Collections.rotate(list, rno);
        
        int k = 0;
        
        for (int i = r1; i <= r2; i++) arr[i][c1] = list.get(k++);
        for (int j = c1 + 1; j <= c2; j++) arr[r2][j] = list.get(k++);
        for (int i = r2 - 1; i >= r1; i--) arr[i][c2] = list.get(k++);
        for (int j = c2 - 1; j > c1; j--) arr[r1][j] = list.get(k++);
        for (int[] row : arr) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }
}