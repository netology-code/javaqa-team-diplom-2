package ru.netology.javaqadiplom;

/**
 * Сберегательный счёт
 * Может иметь баланс только в пределах от указанного минимального до указанного максимального включительно.
 * Не может уходить в минус (минимальный баланс не может быть отрицательным).
 * Имеет ставку - количество процентов годовых на остаток.
 */
public class SavingAccount extends Account {
    protected int minBalance;
    protected int maxBalance;

    /**
     * Создаёт новый объект сберегательного счёта с заданными параметрами.
     * Если параметры некорректны (мин. баланс больше максимального и так далее), то
     * должно выкидываться исключения вида IllegalArgumentException.
     * @param initialBalance - начальный баланс
     * @param minBalance - минимальный баланс
     * @param maxBalance - максимальный баланс
     * @param rate - неотрицательное число, ставка в процентах годовых на остаток
     */
    public SavingAccount(int initialBalance, int minBalance, int maxBalance, int rate) {
        // Баг 1: Проверяется только ставка, а нужно проверить всё
        if (rate < 0) {
            throw new IllegalArgumentException("Накопительная ставка не может быть отрицательной, а у вас: " + rate);
        }
        if (minBalance <0) {
            throw new IllegalArgumentException("Минимальный баланс не может быть отрицательным");
        }
        if (maxBalance <= minBalance) {
            throw new IllegalArgumentException("Максимальный баланс должен быть больше минимального");
        }
        if (initialBalance < minBalance || initialBalance > maxBalance) {
            throw new IllegalArgumentException("Начальный баланс вне лимитов");
        }
        this.balance = initialBalance;
        this.minBalance = minBalance;
        this.maxBalance = maxBalance;
        this.rate = rate;
    }

    /**
     * Операция оплаты с карты на указанную сумму.
     * В результате успешного вызова этого метода, баланс должен уменьшиться
     * на сумму покупки. Если же операция может привести к некорректному
     * состоянию счёта (например, баланс может уйти в минус), то операция должна
     * завершиться вернув false и ничего не поменяв на счёте.
     * @param amount - сумма покупки
     * @return true если операция прошла успешно, false иначе.
     */
    @Override
    public boolean pay(int amount) {
        if (amount <= 0) {
            return false;
        }
        // Баг 2: В коде баланс менялся до проверки
        // Баг 3: Условие было (balance > minBalance), а должно быть (>=), т.к. минимум включительно
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Операция пополнения карты на указанную сумму.
     * В результате успешного вызова этого метода, баланс должен увеличиться
     * на сумму покупки. Если же операция может привести к некорректному
     * состоянию счёта, то операция должна
     * завершиться вернув false и ничего не поменяв на счёте.
     * @param amount - сумма пополнения
     * @return true если операция прошла успешно, false иначе.
     * @param amount
     * @return
     */
    @Override
    public boolean add(int amount) {
        if (amount <= 0) {
            return false;
        }
        // Баг 4: Условие было (< maxBalance), а должно быть (<=), т.к. максимум включительно
        if (balance + amount <= maxBalance) {
        // Баг 5: Было (balance = amount), что просто стирало старый баланс. Нужно прибавлять.
            balance = balance + amount;
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Операция расчёта процентов на остаток счёта при условии, что
     * счёт не будет меняться год. Сумма процентов приводится к целому
     * числу через отбрасывание дробной части (так и работает целочисленное деление).
     * Пример: если на счёте 200 рублей, то при ставке 15% ответ должен быть 30.
     * @return
     */
    @Override
    public int yearChange() {
    // Баг 6: Было (balance / 100 * rate). При балансе 80 рублей и ставке 10 % выходило: 0 * 10 = 0
    // Нужно сначала умножить, чтобы не потерять копейки при делении
        return balance * rate / 100;
    }

    public int getMinBalance() {
        return minBalance;
    }

    public int getMaxBalance() {
        return maxBalance;
    }
}
