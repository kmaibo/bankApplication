package org.ted.bankapplication.model.rule;

public class RecommendationResponse {

    private String productId;
    private String productName;
    private String productText;

    public RecommendationResponse(String productId, String productName, String productText) {
        this.productId = productId;
        this.productName = productName;
        this.productText = productText;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductText() {
        return productText;
    }
}