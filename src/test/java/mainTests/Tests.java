package mainTests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import util.ShippingCost;

public class Tests {

    @Test
    @DisplayName("test_1-positive")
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

    @Test
    @DisplayName("test_2-positive")
    public void test_2() {
        ShippingCost shc = new ShippingCost();
        try {
            Assertions.assertEquals(
                    240.0,
                    shc.getShippingCost(10, false, false, 1)
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("test_3-positive")
    public void test_3() {
        ShippingCost shc = new ShippingCost();
        try {
            Assertions.assertEquals(
                    979.9999999999999,
                    shc.getShippingCost(30, true, true, 2)
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("test_4-positive")
    public void test_4() {
        ShippingCost shc = new ShippingCost();
        try {
            Assertions.assertEquals(
                    640.0,
                    shc.getShippingCost(31, false, false, 3)
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("test_5-negative")
    public void test_5() {
        ShippingCost shc = new ShippingCost();
        try {
            shc.getShippingCost(0, true, true, 0);
        } catch (Exception e) {
            Assertions.assertEquals(
                    "Расстояние не может быть меньше, либо равно 0",
                    e.getMessage()
            );
        }
    }

    @Test
    @DisplayName("test_6-negative")
    public void test_6() {
        ShippingCost shc = new ShippingCost();
        try {
            shc.getShippingCost(31, false, true, 1);
        } catch (Exception e) {
            Assertions.assertEquals(
                    "Хрупкие грузы нельзя возить на расстояние более 30 км",
                    e.getMessage()
            );
        }
    }

    @Test
    @DisplayName("test_7-negative")
    public void test_7() {
        ShippingCost shc = new ShippingCost();
        try {
            shc.getShippingCost(1, true, false, 4);
        } catch (Exception e) {
            Assertions.assertEquals(
                    "Уровни загруженности службы доставки. Значения могут быть: 0; 1; 2; 3",
                    e.getMessage()
            );
        }
    }
}
