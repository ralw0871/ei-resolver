package com.sysco.cdm.eiresolver.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Input model for the earned income resolver.
 * All six hierarchy fields are optional; absent fields are treated as
 * "any" when matching against earned income term type definitions.
 *
 * Hierarchy levels (index order used for binary encoding):
 *   0 - PURCHASING_ENTITY
 *   1 - SUVC
 *   2 - VENDOR
 *   3 - HOUSE
 *   4 - WHSE
 *   5 - ITEM
 *
 * @author : ralw0871
 * date : 5/16/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EiResolverRequest {

    private String purchasingEntity;
    private String suvc;
    private String vendor;
    private String house;
    private String whse;
    private String item;
}

