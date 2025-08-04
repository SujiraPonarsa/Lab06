package test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.TVPlan;

import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;

public class EDDTtest {

    @ParameterizedTest(name = "[{index}] {0}, Offline={1}, Live={2}, Discount={3} => Expected={4}")
    @MethodSource("tvPlanProvider")
    void testPricePerMonth(
            TVPlan.TVPackage pkg, boolean offline, boolean live, boolean discount, Double expected
    ) {
        TVPlan plan = new TVPlan(offline, live, discount);
      /* if (expected == null) {
            // Should be impossible for this condition, expect Exception
            assertThrows(IllegalArgumentException.class, () -> plan.pricePerMonth(pkg));
        } else {*/
            double price = plan.pricePerMonth(pkg);
            assertEquals(expected, price, 0.01);
        }
    

    static Stream<Arguments> tvPlanProvider() {
        return Stream.of(
            Arguments.of(TVPlan.TVPackage.STANDARD, false, false, false, 150.0),  // Rule 1
            Arguments.of(TVPlan.TVPackage.STANDARD, false, false, true, 100.0),   // Rule 2
            Arguments.of(TVPlan.TVPackage.STANDARD, true, true, false, 350.0),    // Rule 3
            Arguments.of(TVPlan.TVPackage.STANDARD, true, true, true, 300.0),     // Rule 4
            Arguments.of(TVPlan.TVPackage.STANDARD, true, false, false, 250.0),   // Rule 5
            Arguments.of(TVPlan.TVPackage.STANDARD, false, true, false, 250.0),   // Rule 6
            Arguments.of(TVPlan.TVPackage.PREMIUM, false, false, false, 350.0),   // Rule 7
            Arguments.of(TVPlan.TVPackage.PREMIUM, false, false, true, 300.0),    // Rule 8
            Arguments.of(TVPlan.TVPackage.PREMIUM, true, true, false, 550.0),     // Rule 9
            Arguments.of(TVPlan.TVPackage.PREMIUM, true, true, true, 500.0),      // Rule 10
            Arguments.of(TVPlan.TVPackage.PREMIUM, true, false, false, 450.0),    // Rule 11
            Arguments.of(TVPlan.TVPackage.PREMIUM, false, true, false, 450.0),    // Rule 12
            Arguments.of(TVPlan.TVPackage.FAMILY, false, false, false, 450.0),    // Rule 13
            Arguments.of(TVPlan.TVPackage.FAMILY, false, false, true, 400.0),     // Rule 14
            Arguments.of(TVPlan.TVPackage.FAMILY, false, true, false, 550.0),     // Rule 15
            Arguments.of(TVPlan.TVPackage.FAMILY, false, true, true, 500.0),      // Rule 16
            // Impossible cases
            Arguments.of(TVPlan.TVPackage.FAMILY, true, false, false, 500.0),      // Rule 17: Impossible
            Arguments.of(TVPlan.TVPackage.FAMILY, true, true, false, 500.0)        // Rule 18: Impossible
        );
    }
}