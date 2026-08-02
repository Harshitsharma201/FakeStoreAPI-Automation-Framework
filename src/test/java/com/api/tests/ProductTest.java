package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.api.base.Product;
import com.api.response.ProductResponse;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import io.restassured.response.Response;

@Epic("E-Commerce Portal")
@Feature("Product Operations")
public class ProductTest {
    
    private Product product;
    
    @BeforeClass
    public void setup() {
        product = new Product();
    }

    @Test
    @Story("Get All Products Test")
    @Severity(SeverityLevel.BLOCKER)
    public void getAllproductTest() {
        
        logStep("Sending fetch Request to get all products");
        Response response = product.getAllProducts();
        
        logStep("Validating HTTP status code and response payload");
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
        
        ProductResponse[] products = response.as(ProductResponse[].class);
        Assert.assertNotNull(products, "Products list should not be null");
        Assert.assertTrue(products.length > 0, "Products list should not be empty");

        System.out.println("Total products: " + products.length);
        System.out.println("First product title: " + products[0].getTitle());

        for (ProductResponse pro : products) {
            System.out.println("----------------------------------------");
            System.out.println("Product ID    : " + pro.getId());
            System.out.println("Title         : " + pro.getTitle());
            System.out.println("Price         : $" + pro.getPrice());
            
            if (pro.getRating() != null) {
                System.out.println("Rating        : " + pro.getRating().getRate());
            }

            // Validating core attributes on each returned product
            Assert.assertTrue(pro.getId() > 0, "Product ID must be greater than 0");
            Assert.assertNotNull(pro.getTitle(), "Product title must not be null");
        }
    }
    
    @Test
    @Story("Get a Product by ID Test")
    @Severity(SeverityLevel.CRITICAL)
    public void getProductByIdTest() {
        
        int productId = 1;
        logStep("Fetching a single product by ID: " + productId);
        Response response = product.getProductById(productId);
        
        logStep("Validating response for single product request");
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");
        
        ProductResponse productResponse = response.as(ProductResponse.class);
        Assert.assertNotNull(productResponse, "Product response payload should not be null");
        Assert.assertEquals(productResponse.getId(), productId, "Retrieved product ID does not match input");
        
        System.out.println("Product Description: " + productResponse.getDescription());
    }
    
    @Step("{0}")
    public void logStep(String stepDescription) {
        // Step logger helper for Allure report breakdown
    }
}