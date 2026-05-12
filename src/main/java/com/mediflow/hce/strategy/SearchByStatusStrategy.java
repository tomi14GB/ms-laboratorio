package com.mediflow.hce.strategy;

import com.mediflow.hce.model.ClinicalRecord;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SearchByStatusStrategy implements SearchStrategy {

    @Override
    public List<ClinicalRecord> search(List<ClinicalRecord> records, String criteria) {
        return records.stream()
                .filter(r -> r.getStatus().name().equalsIgnoreCase(criteria))
                .collect(Collectors.toList());
    }

    @Override
    public String getStrategyName() {
        return "SEARCH_BY_STATUS";
    }
}
