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

@Feature("Create Posts")
public class CreatePostsDataDriven {


    @DataProvider(name = "postTestData")
    public Object[][] getPostTestData() {
        return YamlReader.readYamlAsDataProvider("create-tests.yaml");
    }

    @Test(dataProvider = "postTestData")
    @Description("Create post with data from YAML")
    public void createPostDataDriven(Map<String, Object> testData) {
        String testName = (String) testData.get("testName");

        Post inputPost = new Post();
        inputPost.setTitle((String) testData.get("title"));
        inputPost.setBody((String) testData.get("body"));
        Object userIdObj = testData.get("userId");
        int userId = userIdObj != null ? ((Number) userIdObj).intValue() : 0;
        inputPost.setUserId(userId);

        Post response = ReqSpecBuilders.createPostReq(inputPost)
                .when().post("/posts")
                .then().spec(ResSpecBuilders.resCreated())
                .extract().response().as(Post.class);

        int expectedId = ((Number) testData.get("expectedId")).intValue();
        Assert.assertEquals(response.getId(), expectedId, "ID mismatch for: " + testName);
        Assert.assertEquals(response.getUserId(), userId, "UserId mismatch for: " + testName);
        Assert.assertEquals(response.getTitle(), testData.get("title"), "Title mismatch for: " + testName);
        Assert.assertEquals(response.getBody(), testData.get("body"), "Body mismatch for: " + testName);
    }
}
