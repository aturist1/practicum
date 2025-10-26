package Shipping;

public class ShippingCost {
    /*
    Расчет стоимости доставки
    double distance      - расстояния до пункта назначения
    boolean bigCargo     - габаритов груза (большой - true, маленький - false)
    boolean fragileCargo - хрупкий груз
    int workloadLevel    - уровни загрузки (0 - 1; 1 - 1.2; 2 - 1.4, 3 - 1.6 )

    !!!! Все захардкоженные значения с кода убрать
    */
    public double getShippingCost(double distance, boolean bigCargo, boolean fragileCargo, int workloadLevel) throws Exception {
        double cost = 0.0;

        cost += getCostByDistance(distance);
        cost += getCostByCargo(bigCargo);
        cost += getCostByFragile(distance, fragileCargo);
        cost *= getCostByWorkloadLevel(workloadLevel);

        return cost;
    }

    // Расчет стоимости от расстояния
    private double getCostByDistance(double distance) throws Exception {
        double sum;

        if (distance <= 0) throw new Exception("Расстояние не может быть меньше, либо равно 0");

        if (distance <= 2) sum = 50;
        else if (distance <= 10) sum = 100;
        else if (distance <= 30) sum = 200;
        else sum = 300;

        return sum;
    }

    // Расчет стоимости от габаритов груза
    private double getCostByCargo(boolean bigCargo){
        return (bigCargo) ? 200.0 : 100.0;
    }

    // Расчет стоимости от хрупкости груза
    private double getCostByFragile(double distance, boolean fragileCargo) throws Exception {
        if (distance > 30 && fragileCargo) throw new Exception("Хрупкие грузы нельзя возить на расстояние более 30 км");

        return (fragileCargo) ? 300.0 : 0.0;
    }

    // Расчет стоимости от загруженности службы доставки
    private double getCostByWorkloadLevel(int workloadLevel) throws Exception {
        double rate;

        if (workloadLevel == 0) rate = 1.0;
        else if (workloadLevel == 1) rate = 1.2;
        else if (workloadLevel == 2) rate = 1.4;
        else if (workloadLevel == 3) rate = 1.6;
        else
            throw new Exception("Уровни загруженности службы доставки. Значения могут быть: 0; 1; 2; 3");

        return rate;
    }
}
