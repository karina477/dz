import org.example.StringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringUtilsTest {
    private StringUtils stringUtils;

    @BeforeEach
    void setUp() {
        stringUtils = new StringUtils();
    }

    @ParameterizedTest
    @MethodSource("provideIsPalindrome")
    @DisplayName("Метод проверки палиндрома возвращает корректное значение")
    void shouldCheckIfStringIsPalindrome(String input, boolean expectedResult) {
        boolean result = stringUtils.isPalindrome(input);

        assertEquals(expectedResult, result);
    }

    @ParameterizedTest
    @MethodSource("provideVowel")
    @DisplayName("Подсчёт количества гласных в строке")
    void shouldReturnCorrectVowelCount(String input, int expectedCount) {
        int result = stringUtils.countVowels(input);

        assertEquals(expectedCount, result);
    }


    static Stream<Arguments> provideIsPalindrome() {
        return Stream.of(
                Arguments.of("level", true),
                Arguments.of("hello", false),
                Arguments.of("", true),
                Arguments.of(null, false),
                Arguments.of("RaceCar", true)
        );
    }

    static Stream<Arguments> provideVowel() {
        return Stream.of(
                Arguments.of("hello", 2),
                Arguments.of("xyz", 0),
                Arguments.of("", 0),
                Arguments.of(null, 0),
                Arguments.of("AEIOU", 5)
        );
    }
}
