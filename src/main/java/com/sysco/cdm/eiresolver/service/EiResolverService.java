package com.sysco.cdm.eiresolver.service;

import com.sysco.cdm.eiresolver.entity.pricing.EarnedIncome;
import com.sysco.cdm.eiresolver.entity.pricing.EarnedIncomeDefinition;
import com.sysco.cdm.eiresolver.exception.ErrorInfo;
import com.sysco.cdm.eiresolver.exception.GenericRuntimeException;
import com.sysco.cdm.eiresolver.model.EiResolverRequest;
import com.sysco.cdm.eiresolver.repository.pricing.EarnedIncomeRepository;
import com.sysco.cdm.eiresolver.util.ResolverUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service responsible for resolving the applicable earned income term
 * for a given hierarchy combination.
 *
 * <p>The six hierarchy levels are encoded as a 6-bit binary string where
 * each bit position represents whether that level is present in the request:
 * <pre>
 *   Bit 5 (MSB) - PURCHASING_ENTITY
 *   Bit 4       - SUVC
 *   Bit 3       - VENDOR
 *   Bit 2       - HOUSE
 *   Bit 1       - WHSE
 *   Bit 0 (LSB) - ITEM
 * </pre>
 *
 * @author : ralw0871
 * date : 5/16/26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EiResolverService {

    private final EarnedIncomeRepository earnedIncomeRepository;

    /**
     * Resolve the earned income term applicable to the provided hierarchy request.
     *
     * <p>Encodes the populated hierarchy fields as a decimal key, then searches
     * every loaded {@link EarnedIncomeDefinition} for a matching entry in its
     * {@code processingConfig.hierarchy} map.  The first definition whose
     * hierarchy map contains the derived key is returned.
     *
     * <p><b>Note:</b> full priority/best-match logic is deferred; this method
     * currently returns the first match found across all definitions.
     *
     * @param request : [EiResolverRequest] hierarchy input — all fields optional
     * @return : [EarnedIncome] resolved earned income result
     * @throws GenericRuntimeException with {@link ErrorInfo#NOT_FOUND} when no
     *                                 matching definition is found
     */
    public EarnedIncome resolve(EiResolverRequest request) {
        log.debug("Resolving earned income for request: {}", request);

        List<EarnedIncomeDefinition> definitions = earnedIncomeRepository.findAll();
        log.debug("Loaded {} earned income definition(s)", definitions.size());

        int hierarchyKey = buildHierarchyKey(request);
        log.debug("Encoded hierarchy key: {} (binary: {})",
                hierarchyKey, ResolverUtil.decimalToBinary(hierarchyKey));

        for (EarnedIncomeDefinition definition : definitions) {
            EarnedIncomeDefinition.Configuration config = definition.getProcessingConfig();
            if (config == null || config.getHierarchy() == null) {
                continue;
            }

            Integer matchedValue = config.getHierarchy().get(hierarchyKey);
            if (matchedValue != null) {
                log.debug("Matched definition '{}' at key {} -> value {}",
                        definition.getName(), hierarchyKey, matchedValue);
                return EarnedIncome.builder()
                        .basis(definition.getName())
                        .build();
            }
        }

        log.warn("No earned income definition matched hierarchy key {}", hierarchyKey);
        throw new GenericRuntimeException(ErrorInfo.NOT_FOUND,
                "No earned income definition found for the provided hierarchy combination");
    }

    /**
     * Encode the six hierarchy presence flags into a single decimal integer.
     * Each bit is set to {@code 1} when the corresponding field is non-null
     * and non-blank, {@code 0} otherwise.
     *
     * @param request : [EiResolverRequest] incoming resolver request
     * @return : [int] decimal representation of the 6-bit hierarchy key
     */
    int buildHierarchyKey(EiResolverRequest request) {
        String binary = ""
                + flag(request.getPurchasingEntity())
                + flag(request.getSuvc())
                + flag(request.getVendor())
                + flag(request.getHouse())
                + flag(request.getWhse())
                + flag(request.getItem());
        return ResolverUtil.binaryToDecimal(binary);
    }

    private char flag(String value) {
        return (value != null && !value.isBlank()) ? '1' : '0';
    }
}


