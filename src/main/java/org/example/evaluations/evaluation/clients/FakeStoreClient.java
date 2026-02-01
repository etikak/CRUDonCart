package org.example.evaluations.evaluation.clients;

import org.example.evaluations.evaluation.dtos.FakeStoreCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class FakeStoreClient {

    @Autowired
    private RestTemplateBuilder restTemplateBuilder;
    private static final String BASE_URL = "https://fakestoreapi.com/carts";

    public FakeStoreCart getCartById(Long cartId) {
        //Add your implementation here
        String url = BASE_URL + "/{cartId}";

        return requestForEntity(url, HttpMethod.GET, null, FakeStoreCart.class, cartId).getBody();
    }

    public FakeStoreCart[] getCartsByUserId(Long userId) {
        //Add your implementation here
        String url = BASE_URL + "/user/{userId}";

        return requestForEntity(url, HttpMethod.GET, null, FakeStoreCart[].class, userId).getBody();
    }

    public FakeStoreCart deleteCartById(Long cartId) {
        //Add your implementation here
        String url = BASE_URL + "/{cartId}";

        return requestForEntity(url, HttpMethod.DELETE, null, FakeStoreCart.class, cartId).getBody();


    }

    public FakeStoreCart updateCart(Long cartId,FakeStoreCart request) {
        //Add your implementation here
        String url = BASE_URL + "/{cartId}";

        return requestForEntity(url, HttpMethod.PUT, request, FakeStoreCart.class, cartId).getBody();
    }

    public FakeStoreCart addCart(FakeStoreCart request) {
        //Add your implementation here
        String url = BASE_URL;

        return requestForEntity(url, HttpMethod.POST, request, FakeStoreCart.class,null).getBody();
    }

    private <T> ResponseEntity<T> requestForEntity(String url, HttpMethod httpMethod,@Nullable FakeStoreCart request,Class<T> responseType ,Object uriVariables) throws RestClientException

    {
        RestTemplate restTemplate = restTemplateBuilder.build();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
// headers.set("x-rapidapi-key", "...."); // example

        HttpEntity<Object> entity = new HttpEntity<>(request, headers);

        ResponseEntity<T> response = restTemplate.exchange(url,httpMethod,entity,responseType,uriVariables);



        return response;
    }


}
