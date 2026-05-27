package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WebTablePage;

public class WebTableTest extends BaseTest {

    @Test
    public void verifyAddNewRow() {
        try {
            WebTablePage table = new WebTablePage(driver);

            table.openWebTablePage();

            table.addNewRecord(
                    "Ragavi",
                    "S",
                    "ragavi@test.com",
                    "22",
                    "30000",
                    "QA"
            );

            table.searchRecord("Ragavi");

            Assert.assertTrue(
                    table.isRecordVisible("Ragavi"),
                    "New row not added"
            );

        } catch (Exception e) {
            Assert.fail("Add row test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifySearchRecord() {
        try {
            WebTablePage table = new WebTablePage(driver);

            table.openWebTablePage();

            table.searchRecord("Cierra");

            Assert.assertTrue(
                    table.isRecordVisible("Cierra"),
                    "Searched record not found"
            );

        } catch (Exception e) {
            Assert.fail("Search test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyDeleteRecord() {
        try {
            WebTablePage table = new WebTablePage(driver);

            table.openWebTablePage();

            table.searchRecord("Cierra");

            Assert.assertTrue(
                    table.isRecordVisible("Cierra"),
                    "Record not found before delete"
            );

            table.deleteVisibleRecord();

            Assert.assertTrue(
                    table.isRecordDeleted("Cierra"),
                    "Record was not deleted"
            );

        } catch (Exception e) {
            Assert.fail("Delete test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyPaginationButton() {
        try {
            WebTablePage table = new WebTablePage(driver);

            table.openWebTablePage();

            Assert.assertTrue(
                    table.isPaginationButtonAvailable(),
                    "Pagination button not available"
            );

        } catch (Exception e) {
            Assert.fail("Pagination test failed due to: " + e.getMessage());
        }
    }
}