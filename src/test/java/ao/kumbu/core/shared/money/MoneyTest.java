package ao.kumbu.core.shared.money;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.Currency;

public class MoneyTest {
    @Test
    void shouldRejectNullAmount() {
        assertThatThrownBy(() -> new Money(null, Currency.getInstance("AOA")))
                .isInstanceOf(NullPointerException.class).hasMessage("amount must not be null");
    }

    @Test
    void shouldRejectNullCurrency() {
        assertThatThrownBy(() -> new Money(BigDecimal.ONE, null))
                .isInstanceOf(NullPointerException.class).hasMessage("currency must not be null");
    }
}