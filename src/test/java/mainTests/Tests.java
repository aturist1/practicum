package mainTests;

import org.junit.jupiter.api.*;
import util.ApplProps;
import Shipping.ShippingCost;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class Tests {
    @BeforeAll
    public void getPropertiesForAllTests() {
        System.out.println("=== Start ===");
        ApplProps.getProps("application.properties");
        ApplProps.printProps();
    }

    @AfterAll
    public void afterAllTests() {
        System.out.println("=== End ===");
    }

    @Test
    @DisplayName("test_1")
    public void test_1() {
        ShippingCost shc = new ShippingCost();
        try {
          Assertions.assertEquals(
                  550.0,
                  shc.getShippingCost(2, true, true, 0)
          );
        } catch (Exception e) {
          throw new RuntimeException(e.getMessage());
        }
    }
}
