package com.automation.tests;

import com.automation.pages.CheckboxPage;
import com.automation.pages.DropdownPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ElementsTests extends BaseTest {
	@Test
	public void testCheckboxes() {
	    CheckboxPage checkboxPage = new CheckboxPage(driver);
	    checkboxPage.open();

	    checkboxPage.toggleCheckbox(0);
	    Assert.assertTrue(checkboxPage.isChecked(0), "Checkbox 1 should be checked");

	    checkboxPage.toggleCheckbox(0);
	    Assert.assertFalse(checkboxPage.isChecked(0), "Checkbox 1 should be unchecked");

	    
	    boolean initialState = checkboxPage.isChecked(1);
	    checkboxPage.toggleCheckbox(1);
	    Assert.assertNotEquals(checkboxPage.isChecked(1), initialState,
	            "Checkbox 2 state should change after toggle");
	}
	@Test
	public void testDropdown() {
	    DropdownPage dropdownPage = new DropdownPage(driver);
	    dropdownPage.open();

	    dropdownPage.selectOptionByVisibleText("Option 1");
	    Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 1");

	    dropdownPage.selectOptionByVisibleText("Option 2");
	    Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 2");

	   
	    Assert.assertEquals(dropdownPage.getOptionCount(), 3,
	            "Dropdown should have 3 options");
	}
}
