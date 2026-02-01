package org.example.evaluations.evaluation.dtos;

import lombok.Data;
import org.example.evaluations.evaluation.models.Cart;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
public class FakeStoreCart {
    private Long id;
    private Long userId;
    private String date;
    private List<FakeStoreProduct> products = new ArrayList<>();

    public Cart mapToCart(FakeStoreCart cart)
    {
    Cart basicCart=new Cart();
     basicCart.setId(cart.getId());
     basicCart.setUserId(cart.getUserId());
     basicCart.setDate( new Date(cart.getDate()));
     Map<Long, Double> productMap =
                products.stream()
                        .collect(Collectors.toMap(
                                FakeStoreProduct::getProductId,
                                FakeStoreProduct::getQuantity
                        ));
     basicCart.setProducts(productMap);
    return  basicCart;
    }



}

