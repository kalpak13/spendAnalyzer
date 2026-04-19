package com.ai.project.spendAnalyzer.Repository;

import com.ai.project.spendAnalyzer.Constants.DBQuery;
import com.ai.project.spendAnalyzer.Entity.CategoryWiseSummaryEntity;
import com.ai.project.spendAnalyzer.Entity.SummaryEntity;
import com.ai.project.spendAnalyzer.Entity.TransactionEntity;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
    @Query(value = DBQuery.TRANSACTION_TYPE_SUMMARY , nativeQuery = true)
    List<SummaryEntity> getTransactionSummary(@Param("startDate") LocalDate start, @Param("endDate") LocalDate end);

    @Query(value = DBQuery.TRANSACTION_TYPE_SUMMARY , nativeQuery = true)
    List<CategoryWiseSummaryEntity> getCategoryWiseSummary(@Param("startDate") LocalDate start, @Param("endDate") LocalDate end);


}
