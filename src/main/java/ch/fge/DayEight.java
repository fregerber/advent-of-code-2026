package ch.fge;

public class DayEight {

    public String password(String seed, int start, int length) {
        var builder = new StringBuilder(seed);
        int index = 0;
        while (builder.length() < start + length) {
            var substring = builder.substring(index, index + index + 1);
            var sb = new StringBuilder(substring).reverse();
            builder.append(sb);
            index++;
        }
        return builder.substring(start - 1, start - 1 + length);
    }

    public String password(String seed, long offset, int start, int length) {
        var builder = new StringBuilder(seed);
        int index = 0;
        while (builder.length() < start + length) {
            var substring = builder.substring(index, index + index + 1);
            var sb = new StringBuilder(substring).reverse();
            builder.append(sb);
            index++;
        }
        return builder.substring(start - 1, start - 1 + length);
    }

}
