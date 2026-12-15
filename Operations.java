package com.service;

import com.model.Login;
import com.model.Logout;
import com.model.Payments;
import com.model.Products;
import com.model.Registration;

public abstract class Operations {
    public abstract boolean register(Registration reg);
    public abstract boolean login(Login log);
    public abstract boolean addProduct(Products prod);
    public abstract boolean pay(Payments pay);
    public abstract boolean logout(Logout out);
}