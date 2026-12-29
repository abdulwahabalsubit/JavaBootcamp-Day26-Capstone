package org.example.javabootcampday26capstone.Controller;

import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.Model.*;
import org.example.javabootcampday26capstone.Service.*; // عدّل الأسماء حسب مشروعك
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api/v1/seed")
@RequiredArgsConstructor
public class SeedRestController {

    private static final int COUNT = 10;

    private static final ArrayList<String> CATEGORY_NAMES = new ArrayList<>(Arrays.asList(
            "Electronics", "Fashion", "Gaming", "Books", "Home",
            "Sports", "Beauty", "Toys", "Grocery", "Automotive"
    ));

    private static final ArrayList<String> MERCHANT_NAMES = new ArrayList<>(Arrays.asList(
            "JarirStore", "ExtraShop", "AmazonHub", "NoonMart", "TechZone",
            "UrbanGear", "SmartDeal", "PrimeBox", "MegaSupply", "NovaMarket"
    ));

    private static final ArrayList<String> PRODUCT_NAMES = new ArrayList<>(Arrays.asList(
            "LaptopPro", "WirelessMouse", "SmartWatch", "DeskLamp", "CoffeeMaker",
            "RunningShoes", "Headphones", "Backpack", "Keyboard", "CameraLens"
    ));

    private static final ArrayList<String> USER_ROLES = new ArrayList<>(Arrays.asList(
            "Admin", "Customer"
    ));

    private final CategoryService categoryService;
    private final MerchantService merchantService;
    private final UserService userService;
    private final ProductService productService;
    private final MerchantStockService merchantStockService;

    @GetMapping("/all")
    public ResponseEntity<?> seedAll() {
        ArrayList<Category> categories = createCategories();
        ArrayList<Merchant> merchants = createMerchants();
        ArrayList<User> users = createUsers();
        ArrayList<Product> products = createProducts(categories);
        ArrayList<MerchantStock> stocks = createMerchantStocks(products, merchants, users);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("categories", categories);
        result.put("merchants", merchants);
        result.put("users", users);
        result.put("products", products);
        result.put("merchantStocks", stocks);

        return ResponseEntity.ok(result);
    }

    private ArrayList<Category> createCategories() {
        ArrayList<Category> created = new ArrayList<>();
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < COUNT; i++) {
            String name = pickRandom(CATEGORY_NAMES) + "_" + rnd.nextInt(1000, 9999);
            Category category = new Category(shortId("CAT"), name);
            categoryService.addCategory(category);
            created.add(category);
        }
        return created;
    }

    private ArrayList<Merchant> createMerchants() {
        ArrayList<Merchant> created = new ArrayList<>();
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < COUNT; i++) {
            String name = pickRandom(MERCHANT_NAMES) + "_" + rnd.nextInt(1000, 9999);
            Merchant merchant = new Merchant(shortId("MER"), name);
            merchantService.addMerchant(merchant);
            created.add(merchant);
        }
        return created;
    }

    private ArrayList<User> createUsers() {
        ArrayList<User> created = new ArrayList<>();
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < COUNT; i++) {
            String token = UUID.randomUUID().toString().replace("-", "").substring(0, 6);
            String username = "user_" + token;
            String password = "Pass" + rnd.nextInt(1000, 9999);
            String email = username.toLowerCase() + "@mail.com";
            String role = pickRandom(USER_ROLES);
            double balance = round2(rnd.nextDouble(50.0, 5000.0));

            User user = new User(shortId("USR"), username, password, email, role, balance);
            userService.addUser(user);
            created.add(user);
        }
        return created;
    }

    private ArrayList<Product> createProducts(ArrayList<Category> categories) {
        ArrayList<Category> pool = (categories == null || categories.isEmpty())
                ? new ArrayList<>(categoryService.getCategories())
                : categories;

        ArrayList<Product> created = new ArrayList<>();
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < COUNT; i++) {
            String name = pickRandom(PRODUCT_NAMES) + "_" + rnd.nextInt(100, 999);
            double price = round2(rnd.nextDouble(15.0, 1500.0));
            String categoryId = pool.get(rnd.nextInt(pool.size())).getId();

            Product product = new Product(shortId("PRD"), name, price, categoryId);
            productService.addProduct(product);
            created.add(product);
        }
        return created;
    }

    private ArrayList<MerchantStock> createMerchantStocks(
            ArrayList<Product> products,
            ArrayList<Merchant> merchants,
            ArrayList<User> users
    ) {
        ArrayList<Product> productPool = (products == null || products.isEmpty())
                ? new ArrayList<>(productService.getProducts())
                : products;
        ArrayList<Merchant> merchantPool = (merchants == null || merchants.isEmpty())
                ? new ArrayList<>(merchantService.getMerchants())
                : merchants;
        ArrayList<User> userPool = (users == null || users.isEmpty())
                ? new ArrayList<>(userService.getUsers())
                : users;

        ArrayList<MerchantStock> created = new ArrayList<>();
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        for (int i = 0; i < COUNT; i++) {
            int stock = rnd.nextInt(11, 250);
            String productId = productPool.get(rnd.nextInt(productPool.size())).getId();
            String merchantId = merchantPool.get(rnd.nextInt(merchantPool.size())).getId();
            int index = rnd.nextInt(0, 100);
            String userId = userPool.get(rnd.nextInt(userPool.size())).getId();

            MerchantStock ms = new MerchantStock(shortId("STK"), stock, productId, merchantId, index, userId);
            merchantStockService.addMerchantStock2(ms);
            created.add(ms);
        }
        return created;
    }

    private <T> T pickRandom(ArrayList<T> items) {
        return items.get(ThreadLocalRandom.current().nextInt(items.size()));
    }

    private String shortId(String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}