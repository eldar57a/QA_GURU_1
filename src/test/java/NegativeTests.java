import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class NegativeTests {

    @Test
    void lockedUserTest() {
        open("https://www.saucedemo.com/");
        $("#user-name").setValue("locked_out_user");
        $("[data-test=password]").setValue("secret_sauce");
        $(".submit-button").click();
        $("[data-test=error]").shouldHave(text("Epic sadface: Sorry, this user has been locked out."));
        sleep(7000);
    }

    @Test
     void blockedShippingTest(){
        open("https://www.saucedemo.com/");
        $("#user-name").setValue("error_user");
        $("[data-test=password]").setValue("secret_sauce");
        $(".submit-button").click();
        $("[data-test=shopping-cart-link]").click();
        $("#checkout").click();
        $("#first-name").setValue("Eldar");
        $("#last-name").setValue("Eldar");
        $("#last-name").setValue("200600");
        $("#continue").click();
        $("#last-name").shouldHave(attribute("[placeholder=Last Name]") );
        sleep(5000);
    }
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] arg) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + 00i);
        }
    }
}
