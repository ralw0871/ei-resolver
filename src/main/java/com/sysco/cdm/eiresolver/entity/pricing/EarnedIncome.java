package com.sysco.cdm.eiresolver.entity.pricing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Earned Income
 *
 * @author : ralw0871
 * date : 5/14/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EarnedIncome {

    private BigDecimal value;
    private String basis;
}
