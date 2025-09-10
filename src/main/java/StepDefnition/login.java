package StepDefnition;
import POM.pageobject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.launch;




public class login {
    launch a = new launch();
    @Given("the user is on the login {string}")
    public void the_user_is_on_the_login(String page) throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
         a.launchpage(page);
    }
    @When("user click the webinput tryout button")
    public void user_click_the_webinput_tryout_button() throws InterruptedException
    {
        a.afterLaunch();


    }
    @Then("user enter all the manadatory feilds")
    public void user_enter_all_the_manadatory_feilds() {
        // Write code here that turns the phrase above into concrete actions
        a.enter_all_mandatoryfeilds();
    }


}
