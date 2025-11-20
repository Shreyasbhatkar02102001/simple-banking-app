package com.project.bank.banking_app.service;

import com.opencsv.CSVWriter;
import com.project.bank.banking_app.DTO.TransactionDTO;
import com.project.bank.banking_app.entity.Transaction;
import com.project.bank.banking_app.repository.TransactionRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {

    private TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void saveTransaction(Long accountId, double amount, String transactionType) {
        Transaction transaction =  new Transaction();
        transaction.setAccountId(accountId);
        transaction.setAmount(amount);
        transaction.setTransactionType(transactionType);
        transaction.setTimeStamp(LocalDateTime.now());

        transactionRepository.save(transaction);
    }

    @Override
    public List<TransactionDTO> getAllAccountTransactions(Long accountId) {

        List<Transaction> transactionList = transactionRepository
                                            .findByAccountIdOrderByTimeStampDesc(accountId);

        return transactionList.stream()
                                                .map(this::convertTotransactionDTO)
                                                .collect(Collectors.toList());
    }

    private TransactionDTO convertTotransactionDTO(Transaction transaction){

        return new TransactionDTO(transaction.getId(),
                                    transaction.getAccountId(),
                                    transaction.getAmount(),
                                    transaction.getTransactionType(),
                                    transaction.getTimeStamp());
    }


    @Override
    public ByteArrayInputStream exportTransactionsCsv(Long accountId) {
        List<TransactionDTO> txns = getAllAccountTransactions(accountId);
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             CSVWriter writer = new CSVWriter(new OutputStreamWriter(out))) {

            String[] header = {"id", "accountId", "amount", "transactionType", "timeStamp"};
            writer.writeNext(header);

            for (TransactionDTO t : txns) {
                writer.writeNext(new String[]{
                        String.valueOf(t.id()),
                        String.valueOf(t.accountId()),
                        String.valueOf(t.amount()),
                        t.transactionType(),
                        t.timeStamp().toString()
                });
            }
            writer.flush();
            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public ByteArrayInputStream exportTransactionsPdf(Long accountId) {
        List<TransactionDTO> txns = getAllAccountTransactions(accountId);
        try (PDDocument doc = new PDDocument();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream content = new PDPageContentStream(doc, page);
            PDFont font = PDType1Font.HELVETICA;
            float y = 750;
            content.beginText();
            content.setFont(font, 12);
            content.newLineAtOffset(50, y);
            content.showText("Transaction History for account: " + accountId);
            content.newLineAtOffset(0, -20);

            for (TransactionDTO t : txns) {
                String line = String.format("%d | %s | %.2f | %s", t.id(), t.timeStamp(), t.amount(), t.transactionType());
                content.showText(line);
                content.newLineAtOffset(0, -15);
            }

            content.endText();
            content.close();

            doc.save(out);
            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

}
