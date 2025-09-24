package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.ShippingAddress;
import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.repository.ShippingAddressRepository;
import com.FreshCart.FreshCart.repository.UserRepository;
import com.FreshCart.FreshCart.request.ShippingAddressRequest;
import com.FreshCart.FreshCart.response.ShippingAddressResponse;
import com.FreshCart.FreshCart.util.FindAutheticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ShippingAddressServiceImp implements ShippingAddressService {

    private final UserRepository userRepository;
    private final ShippingAddressRepository shippingAddressRepository;
    private final FindAutheticatedUser findAutheticatedUser;

    public ShippingAddressServiceImp(UserRepository userRepository, ShippingAddressRepository shippingAddressRepository, FindAutheticatedUser findAutheticatedUser) {
        this.userRepository = userRepository;
        this.shippingAddressRepository = shippingAddressRepository;
        this.findAutheticatedUser = findAutheticatedUser;
    }

    @Override
    @Transactional
    public void addAddress(ShippingAddressRequest shippingAddressRequest) {
        User currentUser = findAutheticatedUser.getAuthenticatedUser();
        ShippingAddress shippingAddress = new ShippingAddress();
        shippingAddress.setUser(currentUser);
        shippingAddress.setShippingAddress(shippingAddressRequest.getShippingAddress());
        shippingAddress.setPhoneNumber(shippingAddressRequest.getPhoneNumber());
        shippingAddress.setCity(shippingAddressRequest.getCity());
        shippingAddressRepository.save(shippingAddress);


        }

    @Override
    @Transactional
    public List<ShippingAddressResponse> getUserAddresses() {
        User user = findAutheticatedUser.getAuthenticatedUser();
        List<ShippingAddress> addresses = shippingAddressRepository.findByUserId(user.getId());
if (addresses.isEmpty()){
    throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No address found");
}

        return addresses.stream().map(address -> new ShippingAddressResponse(address.getId(), address.getShippingAddress(), address.getPhoneNumber(), address.getCity(), user.getName())).toList();
    }

    @Override
    @Transactional
    public ShippingAddressResponse getSpecficAddress(Long id) {
        User user = findAutheticatedUser.getAuthenticatedUser();
return shippingAddressRepository.findByUserIdAndId(user.getId(), id)
        .map(address -> new ShippingAddressResponse(address.getId(), address.getShippingAddress(), address.getPhoneNumber(), address.getCity(), user.getName()))
        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"No address found"));
    }

    @Override
    @Transactional
    public void deleteUserAddress(Long id) {
        User user = findAutheticatedUser.getAuthenticatedUser();
      ShippingAddress shippingAddress =   shippingAddressRepository.findByUserIdAndId(user.getId(), id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"No address found"));
        shippingAddressRepository.delete(shippingAddress);
    }
}
