package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class LoginPage {

    //why it is private?
    //1. here the driver which is initialize ia a null object.It don't have life.
    //this driver is just a local variable/current class instance variable
    private WebDriver driver;

    //2.So, to provide life to driver we can create constructor.
    //constructor take same name as a class name
    //it will the first method to execute, when we touch our class
    //driver called here as an argument is
    public LoginPage(WebDriver driver) {
        //this is calling the instance variable
        //3. to call the driver, we can take driver as an argument by creating this LoginPage object in LoginTest Class
        //and that driver you call here in constructor argument with WebDriver
        //and assigning it to the local variable.
        this.driver = driver;
        //we are writing this in consturctor because, this will 1st execute.
        //this init method contains 2 arguments, one is driver and 2nd is this, which refers to the current class driver.
        PageFactory.initElements(driver,this);
    }

    //This is one way we can write our code, Another way is page object model in .5
   // WebElement MakeAppointment =driver.findElement(By.id("btn-make-appointment"));
   // WebElement USERNAME=driver.findElement(By.id("txt-username"));
   // WebElement password=driver.findElement(By.id("txt-password"));
    // WebElement ClickLogin= driver.findElement(By.id("btn-login")).click();

    //By using PAGE OBJECT MODEL
    //at runtime this will be constructed like line 28.
    //here we dont see any driver,then how can it be trigger?
    //for that we have PAGEFACTORY design pattern in constructor, we call initElements method, this pagefactory will create this mehthod
    //initElements-this will trigger initializing all the elements.
    //In interview they can ask you, how this FindBy is called, so this is called by initelements which we can use in constructor, because this will be the 1st class to execute.
    @FindBy(id="txt-username")
     WebElement UserName;

    @FindBy(id="txt-password")
    WebElement Password;

    @FindBy(id="btn-login")
    WebElement SubmitButton;




//Important-Page object should not have any data, it should only focus on elements and actions
    //creating action method
    //6. creating findby and then action method
  public void LoginApplication(String username,String password){

      UserName.sendKeys(username);
      Password.sendKeys(password);
      SubmitButton.click();


  }

    //another action method to go on landingPage, i.e to go on the website and click for login.
    public void GoTo(){
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        WebElement MakeAppointment =driver.findElement(By.id("btn-make-appointment"));
        MakeAppointment.click();
    }






}
