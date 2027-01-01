
import java.util.Scanner;

class VersionControl {

    boolean[] versions;

    public VersionControl(boolean[] versions) {
        this.versions = versions;
    }

    public boolean isBadVersion(int version) {
        return versions[version];
    }
}

public class FirstBadVersion extends VersionControl {

    public FirstBadVersion(boolean[] versions) {
        super(versions);
    }

    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } 
            else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Enter total number of versions:");
        int n = in.nextInt();

        boolean[] versions = new boolean[n + 1];

        System.out.println("Enter 0 for Good and 1 for Bad:");

        for (int i = 1; i <= n; i++) {
            versions[i] = in.nextInt() == 1;
        }

        FirstBadVersion obj = new FirstBadVersion(versions);

        int result = obj.firstBadVersion(n);

        System.out.println("First bad version: " + result);

        in.close();
    }
}
