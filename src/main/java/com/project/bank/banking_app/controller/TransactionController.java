package com.project.bank.banking_app.controller;

import com.project.bank.banking_app.DTO.TransactionDTO;
import com.project.bank.banking_app.service.TransactionService;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class TransactionController {

    private TransactionService transactionService;
//    private final EmailService emailService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping(value = "{id}/transactions")
    public ResponseEntity<List<TransactionDTO>> fetchAccountRelatedTRansactions(@PathVariable("id") Long accountId){

        if (accountId == null){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        List<TransactionDTO> response = transactionService.getAllAccountTransactions(accountId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{accountId}/export/csv")
    public ResponseEntity<Resource> exportCsv(@PathVariable Long accountId) {
        ByteArrayInputStream in = transactionService.exportTransactionsCsv(accountId);
        InputStreamResource resource = new InputStreamResource(in);
        String filename = "txns_account_" + accountId + ".csv";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }

    @GetMapping("/{accountId}/export/pdf")
    public ResponseEntity<Resource> exportPdf(@PathVariable Long accountId) {
        ByteArrayInputStream in = transactionService.exportTransactionsPdf(accountId);
        InputStreamResource resource = new InputStreamResource(in);
        String filename = "txns_account_" + accountId + ".pdf";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}
