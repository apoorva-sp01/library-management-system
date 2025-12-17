package com.library.proj.Service;

import com.library.proj.Entity.FinePayment;
import com.library.proj.Error.ExceptionFound;

import java.util.List;

public interface FineService {

    FinePayment payFine(Integer borrowId, String method) throws ExceptionFound;

    List<FinePayment> findAll();
}
