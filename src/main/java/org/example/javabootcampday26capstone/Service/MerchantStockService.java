package org.example.javabootcampday26capstone.Service;

import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.Model.Merchant;
import org.example.javabootcampday26capstone.Model.MerchantStock;
import org.example.javabootcampday26capstone.Model.Product;
import org.example.javabootcampday26capstone.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final ProductService productService;
    private final MerchantService merchantService;
    private final UserService userService;
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();
    ArrayList<MerchantStock> merchantStocksCart = new ArrayList<>();

    public ArrayList<MerchantStock> getMerchantStocks() {
        return merchantStocks;
    }

    public MerchantStock findMerchantStockById(String id) {
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getId().equalsIgnoreCase(id)) {
            }
        }
        return null;
    }

    public String checkProductAndMerchantAndUser(String productId, String merchantId, String userId) {
        boolean productExists = false;
        boolean merchantExists = false;
        boolean userExists = false;

        for (Product product : productService.getProducts()) {
            if (product.getId().equalsIgnoreCase(productId)) {
                productExists = true;
                break;
            }
        }

        for (Merchant merchant : merchantService.getMerchants()) {
            if (merchant.getId().equalsIgnoreCase(merchantId)) {
                merchantExists = true;
                break;
            }
        }

        if (userId != null) {
            for (User user : userService.getUsers()) {
                if (user.getId().equalsIgnoreCase(userId)) {
                    userExists = true;
                    break;
                }
            }
        }
        if (!productExists)
            return "product not found";
        else if (!merchantExists)
            return "merchant not found";
        else if (!userExists)
            return "user not found";
        else return "exist";
    }

    public boolean addMerchantStock(MerchantStock merchantStock) {
        String productAndMerchant = "";
        productAndMerchant = checkProductAndMerchantAndUser(merchantStock.getProductId(), merchantStock.getMerchantId(), null);
        if (productAndMerchant.equals("exist")) {
            merchantStocks.add(merchantStock);
            return true;
        } else return false;
    }

    public boolean addMerchantStock2(MerchantStock merchantStock) {

        merchantStocks.add(merchantStock);
        return true;
    }


    public String updateMerchantStock(String id, MerchantStock merchantStock) {
        String productAndMerchant = "";
        productAndMerchant = checkProductAndMerchantAndUser(merchantStock.getProductId(), merchantStock.getMerchantId(), null);
        if (productAndMerchant.equals("exist")) {
            for (int i = 0; i < merchantStocks.size(); i++) {
                if (merchantStocks.get(i).getId().equalsIgnoreCase(id)) {
                    merchantStock.setId(merchantStocks.get(i).getId());
                    merchantStocks.set(i, merchantStock);
                    return "updated";
                }
            }
        }
        return productAndMerchant;
    }

    public boolean deleteMerchantStock(String id) {
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getId().equalsIgnoreCase(id)) {
                merchantStocks.remove(merchantStock);
                return true;
            }
        }
        return false;
    }

    public MerchantStock getMerchantStockById(String id) {
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getId().equalsIgnoreCase(id)) {
                return merchantStock;
            }
        }
        return null;
    }

    public MerchantStock getMerchantStockByProduct(String productId) {
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getProductId().equalsIgnoreCase(productId)) {
                return merchantStock;
            }
        }
        return null;
    }

    public ArrayList<MerchantStock> getMerchantStockByMerchant(String merchantId) {
        ArrayList<MerchantStock> merchantStockMerchantList = new ArrayList<>();
        for (MerchantStock merchantStock : merchantStocks) {
            if (merchantStock.getMerchantId().equalsIgnoreCase(merchantId))
                merchantStockMerchantList.add(merchantStock);
        }
        return merchantStockMerchantList;
    }


    public String changeStockByProductOfMerchant(String productId, String merchantId, int amount) {
        boolean productExists = false;
        boolean merchantExists = false;
        for (Product product : productService.getProducts()) {
            if (product.getId().equalsIgnoreCase(productId)) {
                productExists = true;
                break;
            }
        }
        for (Merchant merchant : merchantService.getMerchants()) {
            if (merchant.getId().equalsIgnoreCase(merchantId)) {
                merchantExists = true;
                break;
            }
        }

        if (!productExists) {
            return "product not found";
        } else if (!merchantExists) {
            return "merchant not found";
        } else if (productExists && merchantExists) {
            for (MerchantStock merchantStock : merchantStocks) {
                if (merchantStock.getProductId().equalsIgnoreCase(productId) && merchantStock.getMerchantId().equalsIgnoreCase(merchantId)) {
                    merchantStock.setStock(merchantStock.getStock() + amount);
                    return "updated";
                }
            }
        }
        return "merchantStock not found";
    }

    public String bayProductFromUserDirectly(String productId, String merchantId, String userId) {
        MerchantStock merchantStockExist = null;
        String productAndMerchant = checkProductAndMerchantAndUser(productId, merchantId, userId);
        merchantStockExist = getMerchantStockByProduct(productId);
        if (productAndMerchant.equals("exist") && merchantStockExist.getStock() > 0 && merchantStockExist.getMerchantId().equalsIgnoreCase(merchantId)) {
            for (MerchantStock merchantStock : merchantStocks) {
                if (merchantStock.getProductId().equalsIgnoreCase(productId) && merchantStock.getMerchantId().equalsIgnoreCase(merchantId)) {
                    merchantStock.setStock(merchantStock.getStock() - 1);
                    merchantStock.setUserId(userId);
                    merchantStocksCart.add(merchantStock);
                }
            }
            for(User user: userService.getUsers()){
                if(user.getId().equalsIgnoreCase(userId)){
                    user.setBalance(user.getBalance()-1);
                }
            }
        }
        return productAndMerchant;
    }

}

