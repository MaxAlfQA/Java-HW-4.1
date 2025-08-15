import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BonusServiceTest {
    @Test
    void shouldCalculateForRegisteredAndUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1000;
        boolean registered = true;
        long expected = 30;

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);
        // производим проверку (сравниваем ожидаемый и фактический):

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateForRegisteredAndOverLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1_000_000;
        boolean registered = true;
        long expected = 500;

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateForUnRegisteredUnderLimit() {
        BonusService service = new BonusService();

        long amount = 1000;
        boolean unregistered = false;
        long expected = 10;

        Assertions.assertEquals(expected, service.calculate(amount, unregistered));

    }

    @Test
    void shouldCalculateForUnRegisteredOverLimit() {
        BonusService service = new BonusService();

        long amount = 1_000_000;
        boolean unregistered = false;
        long expected = 500;

        Assertions.assertEquals(expected, service.calculate(amount, unregistered));

    }

}

