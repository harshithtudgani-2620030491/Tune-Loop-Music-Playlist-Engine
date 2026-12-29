
import java.util.Scanner;

public class TuneLoop {

    static final int MAX = 100;
    static String[] titles = new String[MAX];
    static int[] secs = new int[MAX];
    static int size = 0, current = 0;
    static Scanner sc = new Scanner(System.in);

    // 1. Array Insertion - O(1)
    static void add(String title, int duration) {
        if (size == MAX) {
            System.out.println("Playlist is full.");
            return;
        }

        titles[size] = title;
        secs[size] = duration;
        size++;
    }

    // 2. Array Deletion - O(n)
    static void remove(int pos) {
        for (int i = pos; i < size - 1; i++) {
            titles[i] = titles[i + 1];
            secs[i] = secs[i + 1];
        }

        size--;

        if (pos < current)
            current--;

        if (current >= size)
            current = 0;

        System.out.println("Song removed.");
    }

    // Convert seconds into minutes and seconds
    static String time(int s) {
        return String.format("%d:%02d", s / 60, s % 60);
    }

    // 3. Array Traversal - O(n)
    static void show() {
        for (int i = 0; i < size; i++) {
            System.out.println(
                (i == current ? "> " : "  ") +
                (i + 1) + ". " + titles[i] +
                " (" + time(secs[i]) + ")"
            );
        }
    }

    // 4. Circular Indexing - O(1)
    static void move(int step) {
        current = (current + step + size) % size;

        System.out.println("Now playing: " + titles[current]);
    }

    // 5. Recursion - O(n)
    static int total(int i) {
        if (i == size)
            return 0;

        return secs[i] + total(i + 1);
    }

    // 6. Recursive Linear Search - O(n)
    static int search(String key, int i) {
        if (i == size)
            return -1;

        if (titles[i].toLowerCase().contains(key.toLowerCase()))
            return i;

        return search(key, i + 1);
    }

    // 7. Prefix Sum - O(n) construction
    static int rangeTime(int from, int to) {
        int[] prefix = new int[size + 1];

        for (int i = 0; i < size; i++) {
            prefix[i + 1] = prefix[i] + secs[i];
        }

        return prefix[to + 1] - prefix[from];
    }

    // 8. Sliding Window - O(n)
    static void bestSet(int limit) {
        int left = 0, sum = 0;
        int best = 0, start = 0;

        for (int right = 0; right < size; right++) {
            sum += secs[right];

            while (sum > limit) {
                sum -= secs[left];
                left++;
            }

            if (right - left + 1 > best) {
                best = right - left + 1;
                start = left;
            }
        }

        if (best == 0) {
            System.out.println("No song fits in that time.");
        } else {
            System.out.println("Suggested playlist:");

            for (int i = start; i < start + best; i++) {
                System.out.println(titles[i]);
            }

            System.out.println("Total songs: " + best);
        }
    }

    // 9. Two Pointers - O(n)
    static void reverse() {
        for (int l = 0, r = size - 1; l < r; l++, r--) {

            String t = titles[l];
            titles[l] = titles[r];
            titles[r] = t;

            int d = secs[l];
            secs[l] = secs[r];
            secs[r] = d;
        }

        if (size > 0)
            current = size - 1 - current;

        System.out.println("Playlist reversed.");
    }

    // Input Validation
    static int readInt(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);

            try {
                int n = Integer.parseInt(sc.nextLine().trim());

                if (n >= min && n <= max)
                    return n;

            } catch (NumberFormatException e) {
                // Handle invalid input
            }

            System.out.println(
                "Enter a number from " + min + " to " + max
            );
        }
    }

    // Main Method
    public static void main(String[] args) {

        add("Sunrise", 210);
        add("Night Drive", 185);
        add("Raindrops", 240);
        add("Skyline", 200);

        while (true) {

            System.out.println("\n===== TUNELOOP =====");
            System.out.println("1. Show Playlist");
            System.out.println("2. Add Song");
            System.out.println("3. Remove Song");
            System.out.println("4. Next Song");
            System.out.println("5. Previous Song");
            System.out.println("6. Search Song");
            System.out.println("7. Total Duration");
            System.out.println("8. Range Duration");
            System.out.println("9. Fit Songs in Minutes");
            System.out.println("10. Reverse Playlist");
            System.out.println("0. Exit");

            int choice = readInt("Enter choice: ", 0, 10);

            if (choice == 0) {
                System.out.println("Thank you for using TuneLoop!");
                break;
            }

            if (size == 0 && choice != 2) {
                System.out.println("Playlist is empty.");
                continue;
            }

            switch (choice) {

                case 1:
                    show();
                    break;

                case 2:
                    System.out.print("Song title: ");
                    String title = sc.nextLine();

                    int duration = readInt(
                        "Duration in seconds: ", 1, 36000
                    );

                    add(title, duration);
                    break;

                case 3:
                    remove(readInt("Song number: ", 1, size) - 1);
                    break;

                case 4:
                    move(1);
                    break;

                case 5:
                    move(-1);
                    break;

                case 6:
                    System.out.print("Enter song name: ");
                    int i = search(sc.nextLine(), 0);

                    if (i == -1)
                        System.out.println("Song not found.");
                    else
                        System.out.println("Found: " + titles[i]);

                    break;

                case 7:
                    System.out.println("Total: " + time(total(0)));
                    break;

                case 8:
                    int a = readInt("From song: ", 1, size);
                    int b = readInt("To song: ", a, size);

                    System.out.println(
                        "Duration: " + time(rangeTime(a - 1, b - 1))
                    );
                    break;

                case 9:
                    int minutes = readInt("Enter minutes: ", 1, 6000);
                    bestSet(minutes * 60);
                    break;

                case 10:
                    reverse();
                    show();
                    break;
            }
        }

        sc.close();
    }
}
