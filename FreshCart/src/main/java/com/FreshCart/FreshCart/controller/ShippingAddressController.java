package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.ShippingAddress;
import com.FreshCart.FreshCart.request.ShippingAddressRequest;
import com.FreshCart.FreshCart.response.ShippingAddressResponse;
import com.FreshCart.FreshCart.services.ShippingAddressService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shippingaddress")
public class ShippingAddressController {
    private final ShippingAddressService shippingAddressService;

    public ShippingAddressController(ShippingAddressService shippingAddressService) {
        this.shippingAddressService = shippingAddressService;
    }

    @PostMapping("/addAddress")
    private String addAddress(@Valid @RequestBody ShippingAddressRequest shippingAddressRequest){
        shippingAddressService.addAddress(shippingAddressRequest);
        return "Address is added succuessfully";
    }
    @GetMapping("/getUserAddresses")
    private List<ShippingAddressResponse> getUserAddresses(){
       return shippingAddressService.getUserAddresses();
    }
    @GetMapping("/getSpecificAddress/{id}")
    private ShippingAddressResponse getSpecficAddress(@PathVariable Long id){
        return shippingAddressService.getSpecficAddress(id);
    }
    @DeleteMapping("/deleteSpecficAddress/{id}")
    private String deleteSpecficAddress(@PathVariable Long id){
         shippingAddressService.deleteUserAddress(id);
        return "Address deleted successfully";
    }
}
