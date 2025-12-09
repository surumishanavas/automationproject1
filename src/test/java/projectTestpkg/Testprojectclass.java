package projectTestpkg;


import org.testng.annotations.Test;


import projectBasepkg.Baseprojectclass;
import projectPagepkg.Checkoutclasses;
import projectPagepkg.Homepage;
import projectPagepkg.Paymentclasses;
import projectPagepkg.Shopproduct;
import projectutilpkg.Utilproject;

public class Testprojectclass extends Baseprojectclass {
     @Test
     public void verifytest() throws InterruptedException {
    	 Homepage hp=new Homepage(driver);
    	 hp.setpass("1");
    	 hp.setclick();

    	
//    	 Registerpage rp=new Registerpage(driver);
//    	 String xl="C:\\automation\\Automationsheet.xlsx";
//    	 String sheet="Sheet1";
//    	 int rowCount=Utilproject.getRowCount(xl, sheet);
//    	 System.out.println(rowCount);
//    
//    	 for(int i=1;i<rowCount;i++) {
//    		
//    		 int cellCount=Utilproject.getCellCount(xl, sheet, i);
//    		 System.out.println("cell count"+cellCount);
//    		 
//    		 
//    			 String firstname=Utilproject.getCellValue(xl, sheet, i, 0);
//    			 System.out.println("firstname: "+firstname);
//    			 String last=Utilproject.getCellValue(xl, sheet, i, 1);
//    			 System.out.println("lastname: "+last);
//    			 String email=Utilproject.getCellValue(xl, sheet, i, 2);
//    			 System.out.println("email: "+email);
//    			 String password=Utilproject.getCellValue(xl, sheet, i, 3);
//    			 System.out.println("password: "+password);
//    			 
//    			 rp.verifyRegister(firstname, last, email, password);
//    			 rp.verifyClick();
//    			 driver.get("https://foesta-demo.myshopify.com/");
//
//    			
//    			}

    		 
    	 
//    	 Loginclass lc=new Loginclass();
//    	 String xl1="C:\\Users\\Lenovo\\Downloads\\ProjectSheet (1).xlsx";
//    	 String sheet1="Sheet2";
//    	 int rowCount1=Loginutil.getRowCount(xl1, sheet1);
//    	 System.out.println(rowCount1);
//    
//    	 for(int i=1;i<rowCount;i++) {
//    		
//    		 int cellCount=Loginutil.getCellCount(xl1, sheet1, i);
//    		 System.out.println("cell count"+cellCount);
//    		 
//    		 
//    			 String loginemail=Loginutil.getCellValue(xl1, sheet1, i, 0);
//    			 System.out.println("Email: "+loginemail);
//    			 String loginpassword=Loginutil.getCellValue(xl1, sheet1, i, 1);
//    			 System.out.println("Password: "+loginpassword);
//    			 
//    			 lc.verifylogin(loginemail, loginpassword);
//    			 lc.verifyloginclick();
//    	 
//    	 
//    	 
                Shopproduct sp=new Shopproduct(driver);
                sp.verifyShopclick();
                Thread.sleep(1000);
                
                
                Checkoutclasses ckc=new Checkoutclasses(driver);
                String xl="C:\\automation\\Projectautomation.xlsx";
                String sheet="Sheet1";
            	int rowCount=Utilproject.getRowCount(xl, sheet);
        		System.out.println(rowCount);
        		
        		for(int i=1;i<=rowCount;i++) {
        			int cellCount=Utilproject.getCellCount(xl, sheet, i);
        			System.out.println("cell count"+cellCount);
        			
        			for(int j=0;j<cellCount;j+=6) {
        				String  con=Utilproject.getCellValue(xl, sheet, i, j);
        				System.out.println("contact:"+con);
        				String first=Utilproject.getCellValue(xl, sheet, i, j+1);
        				System.out.println("firstname:"+first);
        				String  last=Utilproject.getCellValue(xl, sheet, i, j+2);
        				System.out.println("lastname:"+last);
        				String address=Utilproject.getCellValue(xl, sheet, i, j+3);
        				System.out.println("address:"+address);
        				String  apart=Utilproject.getCellValue(xl, sheet, i, j+4);
        				System.out.println("apartment:"+apart);
        				String city=Utilproject.getCellValue(xl, sheet, i, j+5);
        				System.out.println("city:"+city);
        				
        				ckc.verifyCheckout(con, first, last, address, apart, city);
        				Thread.sleep(1000);
        				driver.get("https://foesta-demo.myshopify.com/password");
        				
//                Paymentclasses payc=new Paymentclasses(driver);
//                payc.verifyCgeckclick();
//     
//     
     
     }
     
        		}}
}
