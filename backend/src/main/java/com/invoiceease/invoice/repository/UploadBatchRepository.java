package com.invoiceease.invoice.repository;

import com.invoiceease.invoice.entity.UploadBatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UploadBatchRepository extends JpaRepository<UploadBatch, Long> {
}