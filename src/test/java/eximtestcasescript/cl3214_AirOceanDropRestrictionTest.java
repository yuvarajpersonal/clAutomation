package eximtestcasescript;

import commonpackage.ExcelUtils;
import commonpackage.RouteMaster;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class cl3214_AirOceanDropRestrictionTest extends RouteMaster {

    public String generateStopNumber() {
        return String.valueOf(new Random().nextInt(100090) + 10);
    }

    public String generateRouteId() {
        return "route" + new Random().nextInt(900);
    }
    String username = System.getenv("username");
    String password = System.getenv("password");

    @Test
    public void verifyAirDropRestrictionCreate() throws IOException {
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        String legId = "1";
        String routeId = generateRouteId();
        String stopNum1 = generateStopNumber();
        String stopNum2 = generateStopNumber();

        navigateToRouteMasterPage(username, password);
        addRoute(routeId, stopNum1);
        addLeg("Air", "Dump Truck",  "Starbucks Regional Depot", "loc-ash1", legId);
        addDrop1("loc-ash1", stopNum1);
        addDrop2("CD_Marietta, OH: Hackbarth Delivery Service, Inc.", stopNum2);
        editRoute(stopNum1, stopNum1);
        String excelPath = System.getProperty("user.dir") + "/RouteUpload.xlsx";
        ExcelUtils.createRouteUploadExcel(excelPath);
        uploadroute();
        System.out.println("Verified Air mode drop restriction.");
        closeEnvironment();
    }

} 