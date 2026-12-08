package locators;

	import org.openqa.selenium.By;

	public class Register_locators {
		
		public static By register_link=By.linkText("Register");
		
		public static By firstname = By.xpath("//input[@id=\"customer.firstName\"]");
		public static By lastname = By.xpath("//input[@id=\"customer.lastName\"]");
		public static By address = By.xpath("//input[@name=\"customer.address.street\"]");
		public static By city = By.xpath("//input[@id=\"customer.address.city\"]");
		public static By state = By.xpath("//input[@id=\"customer.address.state\"]");
		public static By zipcode = By.xpath("//input[@id=\"customer.address.zipCode\"]");
		public static By phone = By.xpath("//input[@id='customer.phoneNumber']");
		public static By number = By.xpath("//input[@name=\"customer.ssn\"]");
		public static By username = By.xpath("//input[@id='customer.username']");
		public static By password = By.xpath("//input[@id=\"customer.password\"]");
		public static By confirm_pass= By.xpath("//input[@id='repeatedPassword']");
		public static By register_btn= By.xpath("//input[@value=\"Register\"]");
		
		
		
		
		public static By logOut=By.xpath("//a[normalize-space()='Log Out']");
	}

