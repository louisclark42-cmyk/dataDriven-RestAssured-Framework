package org.example.utilities;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

public class ResSpecBuilders {
  public static ResponseSpecBuilder baseResponse(){
    return new ResponseSpecBuilder().log(LogDetail.BODY);
  }
  public static ResponseSpecification resOk(){
    return baseResponse()
        .expectStatusCode(200)
        .expectContentType(ContentType.JSON).build();
  }
  public static ResponseSpecification resCreated(){
    return baseResponse()
        .expectStatusCode(201)
        .expectContentType(ContentType.JSON).build();
  }
  public static ResponseSpecification resNotFound(){
    return baseResponse()
        .expectStatusCode(404)
        .expectContentType(ContentType.JSON).build();
  }
}
