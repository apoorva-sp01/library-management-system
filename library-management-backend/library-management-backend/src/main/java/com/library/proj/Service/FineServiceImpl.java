package com.library.proj.Service;

import com.library.proj.Entity.BorrowRecord;
import com.library.proj.Entity.FinePayment;
import com.library.proj.Error.ExceptionFound;
import com.library.proj.Repositry.BorrowRecordRepository;
import com.library.proj.Repositry.FinePaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private FinePaymentRepository finePaymentRepository;

    @Override
    public FinePayment payFine(Integer borrowId, String method) throws ExceptionFound {

        BorrowRecord record = borrowRecordRepository.findById(borrowId)
                .orElseThrow(() -> new ExceptionFound("Borrow record not found"));

        if (record.getFineAmount() <= 0) {
            throw new ExceptionFound("No fine to pay");
        }

        if (Boolean.TRUE.equals(record.getFinePaid())) {
            throw new ExceptionFound("Fine already paid");
        }

        // ✅ MARK FINE AS PAID
        record.setFinePaid(true);

        // ✅ AUTO RETURN AFTER PAYMENT
        record.setReturnDate(new Date());

        borrowRecordRepository.save(record);

        // ✅ SAVE PAYMENT
        FinePayment payment = new FinePayment();
        payment.setBorrowRecord(record);
        payment.setUser(record.getUser());
        payment.setAmount(record.getFineAmount());
        payment.setPaymentMethod(method);
        payment.setPaidAt(new Date());

        return finePaymentRepository.save(payment);
    }


    @Override
    public List<FinePayment> findAll() {
        return finePaymentRepository.findAll();
    }
}
