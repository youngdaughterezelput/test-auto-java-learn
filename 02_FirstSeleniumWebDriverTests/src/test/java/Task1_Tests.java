import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class Task1_Tests {

    // === Полный возврат: отменён и перенесён ===
    @Test
    public void testFullRefundWhenCancelledAndRescheduled() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(100, true, true);
        assertEquals(100, result.intValue());
    }

    @Test
    public void testFullRefundWhenCancelledAndRescheduledEvenAtLastMinute() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(0, true, true);
        assertEquals(100, result.intValue());
    }

    // === Полный возврат: более чем за 240 часов ===
    @Test
    public void testFullRefundWhenMoreThan240HoursBeforeConcert() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(241, false, false);
        assertEquals(100, result.intValue());
    }

    @Test
    public void testFullRefundAt300Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(300, false, false);
        assertEquals(100, result.intValue());
    }

    // === 50%: от 144 до 240 часов включительно ===
    @Test
    public void testFiftyPercentRefundAt144Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(144, false, false);
        assertEquals(50, result.intValue());
    }

    @Test
    public void testFiftyPercentRefundAt200Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(200, false, false);
        assertEquals(50, result.intValue());
    }

    @Test
    public void testFiftyPercentRefundAt240Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(240, false, false);
        assertEquals(50, result.intValue());
    }

    // === 30%: от 4 до 144 часов включительно ===
    @Test
    public void testThirtyPercentRefundAt4Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(4, false, false);
        assertEquals(30, result.intValue());
    }

    @Test
    public void testThirtyPercentRefundAt100Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(100, false, false);
        assertEquals(30, result.intValue());
    }

    @Test
    public void testThirtyPercentRefundAt143Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(143, false, false);
        assertEquals(30, result.intValue());
    }

    // === 0%: 3 часа и меньше ===
    @Test
    public void testZeroRefundAt3Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(3, false, false);
        assertEquals(0, result.intValue());
    }

    @Test
    public void testZeroRefundAt0Hours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(0, false, false);
        assertEquals(0, result.intValue());
    }

    @Test
    public void testZeroRefundAtNegativeHours() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(-5, false, false);
        assertEquals(0, result.intValue());
    }

    // === Комбинированные случаи ===
    @Test
    public void testCancelledButNotRescheduledIn50PercentRange() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(200, true, false);
        assertEquals(50, result.intValue()); // обычные правила применяются
    }

    @Test
    public void testRescheduledButNotCancelledIn30PercentRange() {
        Integer result = Task1_FuncCalcForRefund.getRefundTicketPricePercent(100, false, true);
        assertEquals(30, result.intValue());
    }

    // === Граничные значения ===
    @Test
    public void testBoundary240HoursGives50Percent() {
        assertEquals(50, Task1_FuncCalcForRefund.getRefundTicketPricePercent(240, false, false).intValue());
    }

    @Test
    public void testBoundary241HoursGives100Percent() {
        assertEquals(100, Task1_FuncCalcForRefund.getRefundTicketPricePercent(241, false, false).intValue());
    }

    @Test
    public void testBoundary144HoursGives50Percent() {
        assertEquals(50, Task1_FuncCalcForRefund.getRefundTicketPricePercent(144, false, false).intValue());
    }

    @Test
    public void testBoundary143HoursGives30Percent() {
        assertEquals(30, Task1_FuncCalcForRefund.getRefundTicketPricePercent(143, false, false).intValue());
    }

    @Test
    public void testBoundary4HoursGives30Percent() {
        assertEquals(30, Task1_FuncCalcForRefund.getRefundTicketPricePercent(4, false, false).intValue());
    }

    @Test
    public void testBoundary3HoursGives0Percent() {
        assertEquals(0, Task1_FuncCalcForRefund.getRefundTicketPricePercent(3, false, false).intValue());
    }
}