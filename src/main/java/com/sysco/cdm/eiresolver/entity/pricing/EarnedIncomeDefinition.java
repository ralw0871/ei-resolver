package com.sysco.cdm.eiresolver.entity.pricing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Earned Income Definition
 *
 * @author : ralw0871
 * date : 5/14/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EarnedIncomeDefinition {

    private long termId;
    private String name;
    private Configuration processingConfig;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Configuration {
        private Map<Integer, Integer> hierarchy;
    }
}
