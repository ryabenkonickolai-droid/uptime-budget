import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UptimeBudgetTest {
    @ParameterizedTest
    @CsvSource({"99.9,30,2592", "99.99,1,8", "100,31,0", "0,1,86400"})
    void roundsDownToWholeSeconds(String percent, int days, long expected) {
        assertEquals(expected, UptimeBudget.allowedSeconds(percent, days));
    }

    @ParameterizedTest
    @CsvSource({"-1,30", "100.1,30", "abc,30", "99,0", "99,-1"})
    void rejectsInvalidInput(String percent, int days) {
        assertThrows(IllegalArgumentException.class, () -> UptimeBudget.allowedSeconds(percent, days));
    }
}
