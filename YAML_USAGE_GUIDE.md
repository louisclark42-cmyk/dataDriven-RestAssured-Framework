# YamlReader Usage Guide

## Overview
The `YamlReader` class provides 5 powerful methods for working with YAML files in your tests:

---

## 1️⃣ **readTestData()** - Read test data as List
**Best for:** Getting multiple test scenarios for @DataProvider

```java
List<Map<String, Object>> data = YamlReader.readTestData("create-tests.yaml");
// Returns: List of all test case maps
```

**YAML Format:**
```yaml
posts:
  - testName: "Test 1"
    title: "Post Title"
    userId: 1
  - testName: "Test 2"
    title: "Another Post"
    userId: 2
```

---

## 2️⃣ **readYamlAsDataProvider()** - Ready for TestNG @DataProvider
**Best for:** Direct use with TestNG parameterized tests

```java

@DataProvider(name = "postData")
public Object[][] getPostTestData() {
    return YamlReader.readYamlAsDataProvider("create-tests.yaml");
}

@Test(dataProvider = "postData")
public void createPost(Map<String, Object> testData) {
    String title = (String) testData.get("title");
    int userId = ((Number) testData.get("userId")).intValue();
    // ... test logic
}
```

---

## 3️⃣ **readYamlAsMap()** - Read entire config file
**Best for:** Configuration files (base URLs, credentials, etc.)

```java
Map<String, Object> config = YamlReader.readYamlAsMap("config.yaml");
// Returns: Entire YAML as a Map
```

**YAML Format:**
```yaml
api:
  baseUrl: "https://jsonplaceholder.typicode.com"
  timeout: 5000
database:
  host: "localhost"
  port: 5432
```

---

## 4️⃣ **getValueByPath()** - Get specific values with dot notation
**Best for:** Quick access to nested config values

```java
String baseUrl = (String) YamlReader.getValueByPath("config.yaml", "api.baseUrl");
// Returns: "https://jsonplaceholder.typicode.com"
```

---

## 5️⃣ **mapToPojo()** - Convert YAML data to POJO
**Best for:** Type-safe test data (requires POJO class)

```java
Map<String, Object> data = /* from YAML */;
Post post = YamlReader.mapToPojo(data, Post.class);
// Returns: Post object with all fields populated
```

**Requires POJO to have setters:**
```java
public class Post {
    private String title;
    private String body;
    private int userId;
    
    // Getters and setters needed
    public void setTitle(String title) { this.title = title; }
    // ...
}
```

---

## 📋 Example: Complete Data-Driven Test

```java

@Feature("Create Posts")
public class CreatePostsDataDriven {

    @DataProvider(name = "postTestData")
    public Object[][] getPostTestData() {
        return YamlReader.readYamlAsDataProvider("create-tests.yaml");
    }

    @Test(dataProvider = "postTestData")
    @Description("Create post with data from YAML")
    public void createPostDataDriven(Map<String, Object> testData) {
        // Extract test data
        String testName = (String) testData.get("testName");
        String title = (String) testData.get("title");
        String body = (String) testData.get("body");
        int userId = ((Number) testData.get("userId")).intValue();
        int expectedId = ((Number) testData.get("expectedId")).intValue();

        // Create Post
        Post myPost = new Post();
        myPost.setTitle(title);
        myPost.setBody(body);
        myPost.setUserId(userId);

        // Execute request
        Post response = ReqSpecBuilders.createPostReq(myPost)
                .when().post("/posts")
                .then().spec(ResSpecBuilders.resCreated())
                .extract().response().as(Post.class);

        // Assert
        Assert.assertEquals(response.getId(), expectedId);
        System.out.println("✓ " + testName);
    }
}
```

---

## 📁 Directory Structure

Place YAML files in:
```
src/main/resources/
├── test-data.yaml
├── config.yaml
└── get-test-data.yaml
```

---

## ⚠️ Common Patterns

### Pattern 1: Multiple YAML files for different features
```java
// CreatePosts data
Object[][] createData = YamlReader.readYamlAsDataProvider("test-data/create-posts.yaml");

// GetPosts data
Object[][] getData = YamlReader.readYamlAsDataProvider("test-data/get-posts.yaml");
```

### Pattern 2: Nested test scenarios
```yaml
scenarios:
  positive:
    - name: "Valid post creation"
      title: "Test"
      userId: 1
  negative:
    - name: "Missing title"
      title: null
      userId: 1
```

### Pattern 3: Environment configuration
```yaml
environments:
  dev:
    baseUrl: "https://dev.api.com"
    timeout: 5000
  prod:
    baseUrl: "https://api.com"
    timeout: 10000
```

---

## 🔧 Setup

1. **Add SnakeYAML to pom.xml** (already done in your project):
```xml
<dependency>
    <groupId>org.yaml</groupId>
    <artifactId>snakeyaml</artifactId>
    <version>2.6</version>
</dependency>
```

2. **Create YAML file in src/main/resources/**

3. **Use in your tests**

---

## 💡 Tips

- ✅ Always check for null values before casting
- ✅ Use meaningful test names in YAML for better reporting
- ✅ Keep test data YAML files in src/main/resources/
- ✅ Use descriptive YAML keys (avoid abbreviations)
- ✅ Consider environment-specific YAML files
