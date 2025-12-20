import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class SearchTests {

    @Test
    void yahooSearchTest() {
        open("https://duckduckgo.com/");
        $("#searchbox_input").setValue("pinterest search").pressEnter();
        $("[data-testid=result-title-a]").shouldHave(text("Pinterest"));
        sleep(8000);
    }
}
