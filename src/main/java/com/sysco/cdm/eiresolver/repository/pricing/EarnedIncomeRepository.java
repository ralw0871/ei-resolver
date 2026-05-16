package com.sysco.cdm.eiresolver.repository.pricing;

import com.sysco.cdm.eiresolver.entity.pricing.EarnedIncomeDefinition;

import java.util.List;
import java.util.Optional;

/**
 * Earned income repository database access
 *
 * @author : ralw0871
 * date : 5/15/26
 */
public interface EarnedIncomeRepository {

    /**
     * Fetch all earned income term type definitions from pricing.ei_term_type
     *
     * @return : [List<EarnedIncomeDefinition>] list of all definitions
     */
    List<EarnedIncomeDefinition> findAll();

    /**
     * Fetch a single earned income term type definition by name
     *
     * @param name : [String] term type name
     * @return : [Optional<EarnedIncomeDefinition>] definition if found, empty otherwise
     */
    Optional<EarnedIncomeDefinition> findByName(String name);

    /**
     * Insert a new term type or update processing_config if the name already exists.
     * id and name are never modified on update.
     *
     * @param definition : [EarnedIncomeDefinition] definition to upsert
     * @return : [long] id of the inserted or existing row
     */
    long save(EarnedIncomeDefinition definition);
}
