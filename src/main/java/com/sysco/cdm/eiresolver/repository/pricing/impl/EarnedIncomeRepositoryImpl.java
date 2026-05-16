package com.sysco.cdm.eiresolver.repository.pricing.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.sysco.cdm.eiresolver.entity.pricing.EarnedIncomeDefinition;
import com.sysco.cdm.eiresolver.repository.pricing.EarnedIncomeRepository;
import com.sysco.cdm.eiresolver.util.JsonUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.EmptySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of EarnedIncomeRepository
 *
 * @author : ralw0871
 * date : 5/15/26
 */
@Repository
public class EarnedIncomeRepositoryImpl implements EarnedIncomeRepository {


    private static final RowMapper<EarnedIncomeDefinition> ROW_MAPPER = (rs, rowNum) -> {
        String processingConfigJson = rs.getString("processing_config");

        EarnedIncomeDefinition.Configuration processingConfig = null;
        if (processingConfigJson != null) {
            processingConfig = JsonUtils.convertToObject(
                    processingConfigJson,
                    new TypeReference<>() {
                    }
            );
        }

        return EarnedIncomeDefinition.builder()
                .termId(rs.getLong("ei_term_type_id"))
                .name(rs.getString("name"))
                .processingConfig(processingConfig)
                .build();
    };

    private final NamedParameterJdbcTemplate pricingJdbcTemplate;

    public EarnedIncomeRepositoryImpl(
            @Qualifier("pricingJdbcTemplate") NamedParameterJdbcTemplate pricingJdbcTemplate) {
        this.pricingJdbcTemplate = pricingJdbcTemplate;
    }

    @Override
    public List<EarnedIncomeDefinition> findAll() {
        return pricingJdbcTemplate.query(
                "SELECT ei_term_type_id, name, processing_config FROM ei_term_type",
                EmptySqlParameterSource.INSTANCE,
                ROW_MAPPER
        );
    }

    @Override
    public Optional<EarnedIncomeDefinition> findByName(String name) {
        List<EarnedIncomeDefinition> results = pricingJdbcTemplate.query(
                "SELECT ei_term_type_id, name, processing_config FROM ei_term_type WHERE name = :name",
                new MapSqlParameterSource("name", name),
                ROW_MAPPER
        );
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public long save(EarnedIncomeDefinition definition) {
        String processingConfigJson = definition.getProcessingConfig() != null
                ? JsonUtils.convertToJson(definition.getProcessingConfig())
                : null;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", definition.getName())
                .addValue("processingConfig", processingConfigJson);

        KeyHolder keyHolder = new GeneratedKeyHolder();

        pricingJdbcTemplate.update(
                """
                INSERT INTO ei_term_type (name, processing_config)
                VALUES (:name, :processingConfig)
                ON DUPLICATE KEY UPDATE
                    processing_config = VALUES(processing_config),
                    ei_term_type_id = LAST_INSERT_ID(ei_term_type_id)
                """,
                params,
                keyHolder
        );

        Number key = keyHolder.getKey();
        if (key == null) {
            throw new IllegalStateException("Upsert did not return a generated key for name: " + definition.getName());
        }
        return key.longValue();
    }
}
