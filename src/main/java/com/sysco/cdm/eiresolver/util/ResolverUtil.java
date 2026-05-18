package com.sysco.cdm.eiresolver.util;

import com.sysco.cdm.eiresolver.configuration.EiHierarchy;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Resolver utility function
 *
 * @author : ralw0871
 * date : 5/12/26
 */
public class ResolverUtil {

    private ResolverUtil() {
    }

    /**
     * Calculate the total hierarchy value by summing the values of all provided hierarchy levels
     *
     * @param hierarchy : [List<EiHierarchy>] List of hierarchy levels to sum
     * @return : [Integer] Total combined hierarchy value, or 0 if the list is null or empty
     */
    public static int hierarchyValue(List<EiHierarchy> hierarchy) {
        if (CollectionUtils.isEmpty(hierarchy)) {
            return 0;
        }
        return hierarchy.stream().mapToInt(EiHierarchy::getValue).sum();
    }

    /**
     * Derive the list of EiHierarchy levels represented by the given combined value.
     * Each EiHierarchy level is a bitmask, so a bitwise AND is used to check presence.
     *
     * @param value : [Integer] Combined hierarchy value
     * @return : [List<EiHierarchy>] List of matching hierarchy levels
     */
    public static List<EiHierarchy> resolveHierarchy(int value) {
        return Arrays.stream(EiHierarchy.values())
                .filter(h -> (value & h.getValue()) != 0)
                .collect(Collectors.toList());
    }
}
