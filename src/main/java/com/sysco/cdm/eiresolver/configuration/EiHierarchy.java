package com.sysco.cdm.eiresolver.configuration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 *
 * @author : ralw0871
 * date : 5/18/26
 */
@RequiredArgsConstructor
@Getter
public enum EiHierarchy {

    PURCHASING_ENTITY(32),
    SUVC(16),
    VENDOR(8),
    HOUSE(4),
    WAREHOUSE(2),
    ITEM(1)
    ;
    
    private final int value;
}
