package Resuse;

import org.testng.annotations.*;

public class AnnotationAtrributes {



@Test(description="This is what we are trying")
    public void testone(){
    System.out.println("Okay lets try");
}
//Depends On
@Test
    public void login(){
    System.out.println("Login");
}
@Test(dependsOnMethods = {"login"})
    public void homepage(){
    System.out.println("This is depending");
}

@Test(priority = 2)
    public void priorityTest(){
    System.out.println("Priority");
    }


    @Test (enabled = true)
    public void enabled(){
          System.out.println("Testing enability");
    }


    public static class AnnotationPriority {

        @BeforeSuite
        public void BeforeSuite(){
            System.out.println("Runs First as before suite");
        }
        @BeforeTest
        public void BeforeTest() {
            System.out.println("Runs secondly as before test");
        }
        @BeforeMethod
        public void BeforeMethod(){
            System.out.println("Runs forthly as beforemethod");
        }

        @BeforeClass
        public void BeforeClass(){
            System.out.println("Runs thirdly as BeforeClass");
        }

        @Test
        public void Test(){
            System.out.println("This is the testing method");
        }
        @AfterMethod
        public void AfterMethod(){
            System.out.println("Runs sixth as After method");
        }
        @AfterClass
        public void AfterClass(){
            System.out.println("Runs seveneth as After class");
        }
        @AfterTest
        public void AfterTest(){
            System.out.println("Runs eighth as After test");
        }
        @AfterSuite
        public void AfterSuite(){
            System.out.println("This is the last");
        }













    }
}
