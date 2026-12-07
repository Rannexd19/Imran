package  Bubblesortt;

import java.util.Arrays;

public class BubbleSoorrt {
    public static void main(String[] args) {
    int[] data = {400, 200, 300, 100};
        int n = data.length;

        // Loop luar: mengatur berapa kali proses putaran dilakukan
        for (int i = 0; i < n - 1; i++) {
            // Loop dalam: membandingkan dua angka yang bersebelahan
            for (int j = 0; j < n - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    // Tukar posisi jika angka kiri lebih besar dari kanan
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }

        System.out.println("Hasil Bubble Sort: " + Arrays.toString(data));
    }
}
