import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) {
        int n = 1000;
        int count = countEmirp(n);

        System.out.println("Кількість надпростих чисел до " + n + ": " + count);
    }

    private static int countEmirp(int n) {
        boolean[] isPrime = sieve(n);

        return (int) IntStream.rangeClosed(2, n)
                .parallel()
                .filter(i -> isPrime[i])
                .filter(i -> {
                    int rev = reverse(i);
                    return i != rev && rev <= n && isPrime[rev];
                })
                .count();
    }
    private static boolean[] sieve(int n) {
        boolean[] isPrime = new boolean[n + 1];
        IntStream.rangeClosed(2, n).forEach(i -> isPrime[i] = true);

        IntStream.rangeClosed(2, (int) Math.sqrt(n))
                .filter(i -> isPrime[i])
                .flatMap(IntStream::of)
                .forEach(i ->
                        IntStream.iterate(i * i, j -> j <= n, j -> j + i)
                                .forEach(j -> isPrime[j] = false)
                );

        return isPrime;
    }

    private static int reverse(int num) {
        return Integer.parseInt(new StringBuilder().append(num).reverse().toString());
    }
}