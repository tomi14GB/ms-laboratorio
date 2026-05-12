package com.mediflow.hce.strategy;

import com.mediflow.hce.model.ClinicalRecord;

import java.util.List;

public interface SearchStrategy {
    List<ClinicalRecord> search(List<ClinicalRecord> records, String criteria);
    String getStrategyName();
}
