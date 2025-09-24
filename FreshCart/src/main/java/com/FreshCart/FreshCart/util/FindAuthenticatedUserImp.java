package com.FreshCart.FreshCart.util;

import com.FreshCart.FreshCart.entity.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class FindAuthenticatedUserImp implements FindAutheticatedUser {
    @Override
        public User getAuthenticatedUser() {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication() ;
            if (authentication == null || !authentication.isAuthenticated() ||  authentication.getPrincipal().equals("annymousUser")){
                throw new AccessDeniedException("Authentication Required");
            }

            return  (User) authentication.getPrincipal();    }
    }


