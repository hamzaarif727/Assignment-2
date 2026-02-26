package Practice;
import java.util.Scanner;
public class ERO_1 {
    public static void main() {

        Scanner read = new Scanner(System.in);

        float[][] m = {{1, 0, 5, 1, 0, 0},
                        {9, 6, 4, 0, 1, 0},
                        {2, 8, 2, 0, 0, 1}};

        for(int c=0;c<6;c++){
            m[1][c] = m[1][c]- 9*m[0][c]; //R2-9r1
        }
        for(int c=0;c<6;c++){
            m[2][c] = m[2][c]- 2*m[0][c]; //R3-2R1
        }
        for(int c=0;c<6;c++){
            m[1][c] = m[1][c] * 1/6; //R2 X 1/6
        }
        for(int c=0;c<6;c++){
            m[2][c] = m[2][c]- 8*m[1][c]; //R3-8R2
        }
        for(int c=0;c<6;c++){
            m[2][c] = m[2][c] * 3/140; //R3 X 3/140
        }
        for(int c=0;c<6;c++){
            m[0][c] = m[0][c]- 5*m[2][c]; //R1-5R3
        }
        for(int c=0;c<6;c++){
            m[1][c] = m[1][c] + (41/6) * m[2][c]; //R2 + 41/6 X R3
        }




        System.out.println(" Here the final result: ");
        for(int i=0;i<3;i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("where, Inverse is ");
        for(int r=0;r<3;r++){
            for(int c=3;c<6;c++){
                System.out.print(m[r][c] + " ");
            }
            System.out.println();
        }
    }
}
