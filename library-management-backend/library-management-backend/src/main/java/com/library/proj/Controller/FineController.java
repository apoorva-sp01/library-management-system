package com.library.proj.Controller;

import com.library.proj.Entity.FinePayment;
import com.library.proj.Error.ExceptionFound;
import com.library.proj.Service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    // User: pay fine for a borrow record
    @PostMapping("/pay")
    public FinePayment payFine(@RequestBody Map<String, String> payload) throws ExceptionFound {
        Integer borrowId = Integer.parseInt(payload.get("borrowId"));
        String method = payload.get("method");
        return fineService.payFine(borrowId, method);
    }

    // Admin: view all fine payments
    @GetMapping
    public List<FinePayment> getAll() {
        return fineService.findAll();
    }
}
