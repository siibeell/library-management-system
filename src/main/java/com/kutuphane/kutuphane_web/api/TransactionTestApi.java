package com.kutuphane.kutuphane_web.api;

import com.kutuphane.kutuphane_web.service.OduncService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionTestApi {

    private final OduncService oduncService;

    public TransactionTestApi(OduncService oduncService) {
        this.oduncService = oduncService;
    }

    @GetMapping("/api/transaction-test")
    public String testRollback() {
        oduncService.oduncVerRollbackTest(1, 1);
        return "Bu yazı asla görünmemeli";
    }
}
