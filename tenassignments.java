void main() {
    Scanner sc = new Scanner(System.in);

    // ЗАДАЧА 1

    int[] first = {1, 7, 9, 6, 5, 4, 1, 6};
    System.out.print(first[0] + " ");
    System.out.print(first[2] + " ");
    System.out.print(first[4] + " ");
    System.out.print(first[6] + " ");
    System.out.println(" ");
    System.out.println(" ");

    // ЗАДАЧА 2

    int[] second = {-4, 7, -9, 2, -5, 8, -1, 6};
    int sym = 0;
    for (int i : second) {
        if (i > 0) {
            sym += i;
        }
    }
    System.out.println("Sym: " + sym);
    System.out.println(" ");

    // ЗАДАЧА 3 (With scanner)

    int[] third = new int[8];
    int count = 0;
    for (int i = 0; i < third.length; i++) {
        int input = sc.nextInt();
        third[i] = input;
        if (third[i] >= 10 && third[i] <= 20) {
            count++;
        }
    }
    for (int i: third){
        System.out.print(i + " ");
    }
    System.out.println("\nCount: " + count);

    // ЗАДАЧА 4

    int[] fourth = {1, 10, 5, 0, 4, 2, 6};
    int min = fourth[0];
    int minIndex = 0;
    for (int i = 0; i < fourth.length; i++) {
        if (fourth[i] < min) {
            min = fourth[i];
            minIndex = i;
        }
    }
    System.out.print("Min: " + min + "  index: " + minIndex);
    System.out.println(" ");

    // ЗАДАЧА 5

    int[] fifth = {0, -1, 3, 1, -7, 6};
    for (int i = 0; i < fifth.length; i++) {
        fifth[i] += 5;
    }
    for (int i = 0; i < fifth.length; i++) {
        System.out.print(fifth[i] + " ");
    }
    System.out.println(" ");
    System.out.println(" ");

    // ЗАДАЧА 6

    int[] sixth = {0, -1, 3, 1, -7, 6, 5, 2};
    int counters = 0;
    for (int i : sixth) {
        if (sixth[0] < i) {
            counters++;
        }
    }
    System.out.println("Counters: " + counters);

    // ЗАДАЧА 7

    int[] seventh = {5, 1, 3, 10, 8, 12, 5, 3};
    int eveno = 0;
    for (int i : seventh) {
        if (i % 2 == 0) {
            eveno++;
        }
    }
    System.out.println("Even: " + eveno);
    int[] even = new int[eveno];
    int index = 0;
    for (int i : seventh) {
        if (i % 2 == 0) {
            even[index] = i;
            index++;
        }
    }
    for (int i : even) {
        System.out.print(i + " ");
    }


    // ЗАДАЧА 8

    int[] eight = {18, 20, 30, 19, 21, 24, 16};
    int sym1 = 0;
    int above = 0;
    for (int i : eight) {
        sym1 += i;
    }
    int average = sym1 / eight.length;
    for (int i : eight) {
        if (i > average) {
            above++;
        }
    }
    System.out.println("\nAverage: " + (sym1 / eight.length));
    System.out.println("Above: " + above);
    System.out.println(" ");


    // ЗАДАЧА 9

    int[][] nine = {{1, 2, 3}, {4, 5, 6}};
    for (int i = 0; i < nine.length; i++) {
        for (int j = 0; j < nine[i].length; j++) {
            System.out.print(nine[i][j] + " ");
        }
        System.out.println(" ");
    }

    // ЗАДАЧА 10

    int[][] ten = {
            {1, 0, 3},
            {0, 5, 0},
            {7, 0, 9}
    };
    int zeros = 0;
    for (int i = 0; i < ten.length; i++) {
        for (int j = 0; j < ten[i].length; j++) {
            if (ten[i][j] == 0) {
                zeros++;
            }
        }
    }
    System.out.println("\nZeros: " + zeros);
}