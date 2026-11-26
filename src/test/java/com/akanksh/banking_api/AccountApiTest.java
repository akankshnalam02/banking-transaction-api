
package com.akanksh.banking_api;

import org.junit.jupiter.api.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.Map;

class AccountApiTest {

    private static final String BASE_URL = "http://localhost:8080";

    // Helper method to create a test account
    private long createAccount(String ownerName, double balance) {

        Response response =
            given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(Map.of(
                    "ownerName", ownerName,
                    "balance", balance,
                    "accountType", "SAVINGS",
                    "active", true
                ))
            .when()
                .post("/api/accounts")
            .then()
                .statusCode(201)
                .extract()
                .response();

        return response.jsonPath().getLong("id");
    }

    @Test
    void verifyGetAllAccounts() {

        String owner = "GetAll Test";

        createAccount(owner, 5000);

        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/accounts")
        .then()
            .statusCode(200)
            .body("ownerName", hasItem(owner));
    }

    @Test
    void verifyCreateAccount() {

        given()
            .baseUri(BASE_URL)
            .contentType("application/json")
            .body(Map.of(
                "ownerName", "Create Test",
                "balance", 5000.0,
                "accountType", "SAVINGS",
                "active", true
            ))
        .when()
            .post("/api/accounts")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("accountNumber", startsWith("ACC-"))
            .body("ownerName", equalTo("Create Test"))
            .body("balance", equalTo(5000.0f))
            .body("accountType", equalTo("SAVINGS"))
            .body("active", equalTo(true));
    }

    @Test
    void verifyGetAccountById() {

        long accountId = createAccount("GetById Test", 5000);

        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/accounts/" + accountId)
        .then()
            .statusCode(200)
            .body("id", equalTo((int) accountId))
            .body("ownerName", equalTo("GetById Test"));
    }

    @Test
    void verifyDeposit() {

        long accountId = createAccount("Deposit Test", 5000);

        given()
            .baseUri(BASE_URL)
            .queryParam("amount", 1000)
        .when()
            .post("/api/accounts/" + accountId + "/deposit")
        .then()
            .statusCode(200)
            .body("balance", equalTo(6000.0f));
    }

    @Test
    void verifyWithdraw() {

        long accountId = createAccount("Withdraw Test", 5000);

        given()
            .baseUri(BASE_URL)
            .queryParam("amount", 1000)
        .when()
            .post("/api/accounts/" + accountId + "/withdraw")
        .then()
            .statusCode(200)
            .body("balance", equalTo(4000.0f));
    }

    @Test
    void verifyTransfer() {

        long senderId = createAccount("Transfer Sender", 5000);
        long receiverId = createAccount("Transfer Receiver", 2000);

        given()
            .baseUri(BASE_URL)
            .queryParam("fromId", senderId)
            .queryParam("toId", receiverId)
            .queryParam("amount", 1000)
        .when()
            .post("/api/transfer")
        .then()
            .statusCode(200)
            .body(containsString("transferred"));

        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/accounts/" + senderId)
        .then()
            .statusCode(200)
            .body("balance", equalTo(4000.0f));

        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/accounts/" + receiverId)
        .then()
            .statusCode(200)
            .body("balance", equalTo(3000.0f));
    }

    @Test
    void verifyTransactionHistory() {

        long accountId = createAccount("History Test", 5000);

        given()
            .baseUri(BASE_URL)
            .queryParam("amount", 500)
        .when()
            .post("/api/accounts/" + accountId + "/deposit")
        .then()
            .statusCode(200);

        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/transactions/" + accountId)
        .then()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(1))
            .body("type", hasItem("DEPOSIT"));
    }

    @Test
    void verifyRejectZeroDeposit() {

        long accountId = createAccount("Zero Deposit Test", 5000);

        given()
            .baseUri(BASE_URL)
            .queryParam("amount", 0)
        .when()
            .post("/api/accounts/" + accountId + "/deposit")
        .then()
            .statusCode(400)
            .body("success", equalTo(false));
    }

    @Test
    void verifyRejectInsufficientBalanceWithdrawal() {

        long accountId = createAccount("Insufficient Test", 5000);

        given()
            .baseUri(BASE_URL)
            .queryParam("amount", 6000)
        .when()
            .post("/api/accounts/" + accountId + "/withdraw")
        .then()
            .statusCode(400)
            .body("success", equalTo(false));
    }

    @Test
    void verifyRejectAccountBelowMinimumBalance() {

        given()
            .baseUri(BASE_URL)
            .contentType("application/json")
            .body(Map.of(
                "ownerName", "Invalid Balance Test",
                "balance", 100.0,
                "accountType", "SAVINGS",
                "active", true
            ))
        .when()
            .post("/api/accounts")
        .then()
            .statusCode(400)
            .body("success", equalTo(false));
    }
}
