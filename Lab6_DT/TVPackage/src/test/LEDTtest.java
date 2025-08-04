package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import sqa.main.TVPlan;

public class LEDTtest {

    @ParameterizedTest(name = "Rule {index}: Package={0}, Offline={1}, Live={2}, Discount={3} => Expected={4} Baht/month")
    @CsvSource({
        "STANDARD, false, true, true, 200.0",//1
        "STANDARD, true, false, true, 200.0",//2
        "PREMIUM, false, true, false, 450.0",//3
        "STANDARD, false, true, false, 250.0",//4
        "PREMIUM, true, true, true, 500.0",//5
        "STANDARD, false, false, true, 100.0",//6
        "PREMIUM, false, false, true, 300.0",//7
        "PREMIUM, false, true, false, 450.0",//8
        "PREMIUM, false, false, false, 350.0",//9
        "FAMILY, false, true, false, 550.0",//10
        "FAMILY, false, true, true, 500.0",//11
        "FAMILY, false, false, true, 400.0",//12
        "STANDARD, true, false, false, 250.0",//13
        "FAMILY, true, false, true, 500.0",//14
        "FAMILY, true, false, false, 550",//15
        "FAMILY, true, true, true, 600",//16
        

    })
    public void testPricePerMonth(TVPlan.TVPackage tvPackage, boolean offline, boolean live, boolean discount, double expected) {
        TVPlan plan = new TVPlan(offline, live, discount);
        assertEquals(expected, plan.pricePerMonth(tvPackage), 0.001);
    }
}
