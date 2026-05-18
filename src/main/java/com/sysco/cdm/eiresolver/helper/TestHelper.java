package com.sysco.cdm.eiresolver.helper;

import com.sysco.cdm.eiresolver.entity.pricing.EarnedIncomeDefinition;
import com.sysco.cdm.eiresolver.repository.pricing.EarnedIncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 *
 * @author : ralw0871
 * date : 5/16/26
 */
@Component
@RequiredArgsConstructor
public class TestHelper {

    private final EarnedIncomeRepository incomeRepository;

    @Bean
    public int testBean() {
        Optional<EarnedIncomeDefinition> overage = incomeRepository.findByName("OVERAGE");

        EarnedIncomeDefinition.Configuration overageConfig = EarnedIncomeDefinition.Configuration.builder()
                .
                .build();
        return 1;
    }
}
