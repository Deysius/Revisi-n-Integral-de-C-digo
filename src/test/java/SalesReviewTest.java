package src.main.java;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import src.main.java.SalesReview;

public class SalesReviewTest {

    @Test
    void debeCalcularSinDescuentoCuandoHayMenosDeDiezUnidades() {
        SalesReview salesReview = new SalesReview();

        List<SalesReview.Sale> sales = List.of(
                new SalesReview.Sale("Mouse", 10.0, 3),
                new SalesReview.Sale("Keyboard", 10.0, 5)
        );

        double result = salesReview.calc(sales, false);

        assertEquals(80.0, result, 0.001);
    }

    @Test
    void debeAplicarDescuentoCuandoHayDiezUnidades() {
        SalesReview salesReview = new SalesReview();

        List<SalesReview.Sale> sales = List.of(
                new SalesReview.Sale("Mouse", 20.0, 5),
                new SalesReview.Sale("Keyboard", 30.0, 5)
        );

        double result = salesReview.calc(sales, false);

        assertEquals(225.0, result, 0.001);
    }

    @Test
    void debeAplicarDescuentoAdicionalParaClienteVip() {
        SalesReview salesReview = new SalesReview();

        List<SalesReview.Sale> sales = List.of(
                new SalesReview.Sale("Mouse", 60.0, 1),
                new SalesReview.Sale("Keyboard", 50.0, 7),
                new SalesReview.Sale("Monitor", 20.0, 2)
        );

        double result = salesReview.calc(sales, true);

        assertEquals(384.75, result, 0.001);
    }
}