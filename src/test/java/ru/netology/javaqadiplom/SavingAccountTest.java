package ru.netology.javaqadiplom;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingAccountTest {

    //1. Тесты на пополнение (Метод ADD)

    @Test
    public void shouldAddWithinLimits() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        account.add(3_000);

        Assertions.assertEquals(5_000, account.getBalance());
    }

    @Test
    public void shouldAddExactlyToMaxBalance() {
        // БАГ: В исходном коде стоит < maxBalance, поэтому ровно до лимита не пополняет
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        account.add(8_000);

        Assertions.assertEquals(10_000, account.getBalance());
    }

    @Test
    public void shouldNotAddAboveMaxBalance() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        boolean result = account.add(9_000); // Итого было бы 11_000

        Assertions.assertFalse(result);

        Assertions.assertEquals(2_000, account.getBalance());
    }

    @Test
    public void shouldNotAddNegativeAmount() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        boolean result = account.add(-500);

        Assertions.assertFalse(result);

        Assertions.assertEquals(2_000, account.getBalance());
    }
    // Тесты на оплату (Метод PAY)

    @Test
    public void shouldPayWithinLimits() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        account.pay(
                500);

        Assertions.assertEquals(
                1_500, account.getBalance());
    }

    @Test
    public void shouldPayExactlyToMinBalance() {
        // БАГ: В исходном коде стоит > minBalance, поэтому до границы не дает оплатить
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        account.pay(
                1_000);

        Assertions.assertEquals(
                1_000, account.getBalance());
    }

    @Test
    public void shouldNotPayBelowMinBalance() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5);

        boolean result = account.pay(
                1_500); // Остаток был бы 500 < 1000

        Assertions.assertFalse(result);

        Assertions.assertEquals(
                2_000, account.getBalance());
    }

    // Тесты на прценты (Метод YEARCHANGE)

    @Test
    public void shouldCalculateRateNormalBalance() {
        SavingAccount account = new SavingAccount(
                200,
                100,
                1_000,
                15);

        Assertions.assertEquals(
                30, account.yearChange());
    }

    @Test
    public void shouldCalculateRateSmallBalance() {
        // БАГ: Из-за деления перед умножением (80/100 * 10) выдаст 0 вместо 8
        SavingAccount account = new SavingAccount(
                80,
                50,
                1_000,
                10);

        Assertions.assertEquals(
                8, account.yearChange());
    }

    // Тесты на конструктор (Проверка исключений)

    @Test
    public void shouldThrowExceptionIfRateIsNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(
                    2_000,
                    1_000,
                    10_000,
                    -5);
        });
    }

    @Test
    public void shouldThrowExceptionIfMinGreaterThanMax() {
        // БАГ: Исходный код позволяет создать такой счет
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(
                    2_000,
                    5_000,
                    1_000,
                    5);
        });
    }

    @Test
    public void shouldThrowExceptionIfInitialLessThanMin() {
        // БАГ: Исходный код позволяет создать счет с балансом меньше лимита
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(
                    500,
                    1_000,
                    10_000,
                    5);
        });
    }
}

