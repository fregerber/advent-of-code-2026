package ch.fge;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DayOne {

    private static final int MAX_IDS = 3;

    public Long multiplyIds(List<Integer> ids, boolean mostToLeast) {
        Map<Integer, Long> countById = ids.stream()
            .collect(Collectors.groupingBy(o -> o, Collectors.counting()));

        Comparator<Long> comparator = mostToLeast ? Comparator.reverseOrder() : Comparator.naturalOrder();

        return countById.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(comparator))
            .limit(MAX_IDS)
            .map(e -> BigInteger.valueOf(e.getKey()))
            .reduce(BigInteger.ONE, BigInteger::multiply)
            .longValue();
    }
}
