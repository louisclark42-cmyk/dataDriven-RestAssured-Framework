package org.example.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.example.pojo.Post;
import org.example.utilities.ReqSpecBuilders;
import org.example.utilities.ResSpecBuilders;
import org.example.utilities.YamlReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

@Feature("Delete Posts")
public class DeletePosts {

    @DataProvider(name = "postTestData")
    public Object[][] getPostTestData() {
      return YamlReader.readYamlAsDataProvider("delete-tests.yaml");
    }

    @Test(dataProvider = "postTestData")
    @Description("Delete posts with data from YAML")
    public void createPostDataDriven(Map<String, Object> testData) {
      String testName = (String) testData.get("testName");
      Object userIdObj = testData.get("userId");
      int userId = userIdObj != null ? ((Number) userIdObj).intValue() : 0;
       Integer responseStatus = ReqSpecBuilders.deletePostReq(userId)
              .when().delete("/posts/{id}")
              .then().extract().statusCode();
       Assert.assertEquals(responseStatus,testData.get("expectedStatus"),"Incorrect status for: " + testName);
    }
  }


