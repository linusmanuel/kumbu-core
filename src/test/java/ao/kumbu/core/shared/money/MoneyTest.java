package ao.kumbu.core.shared.money;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Currency;

public class MoneyTest {
    @Test
    void shouldRejectNullAmount() {
        assertThatThrownBy(() -> new Money(null, Currency.getInstance("AOA")))
                .isInstanceOf(NullPointerException.class);
    }
}
