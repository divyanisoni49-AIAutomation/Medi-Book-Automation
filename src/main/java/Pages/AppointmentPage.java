package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AppointmentPage {

    WebDriver driver;

    public AppointmentPage(WebDriver driver) {
    }

    public void AppointmentPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "combo_facility")
    WebDriver Facility;

    @FindBy(id = "chk_hospotal_readmission")
    WebDriver HospitalReadmission;

    @FindBy(id = "radio_program_medicaid")
    WebDriver Medicaid;

    @FindBy(id = "txt_visit_date")
    WebDriver VisitDate;

    @FindBy(id = "txt_comment")
    WebDriver Comment;

    @FindBy(id = "btn-book-appointment")
    public WebDriver BookAppointment;


    public void BookAppointment(String facilityName, boolean b, String medicaid, String date, String s) {

    }
}
