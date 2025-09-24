package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.ShippingAddress;
import com.FreshCart.FreshCart.request.ShippingAddressRequest;
import com.FreshCart.FreshCart.response.ShippingAddressResponse;

import java.util.List;
import java.util.Optional;

public interface ShippingAddressService {
    void addAddress(ShippingAddressRequest shippingAddressRequest);
    List<ShippingAddressResponse> getUserAddresses();
    ShippingAddressResponse getSpecficAddress(Long id);
    void deleteUserAddress(Long id);

}
