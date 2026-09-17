package com.kernotec.chatbootwp.common.jpa.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort.Order;

public class PageableUtil {

    public static Direction getSortDirection(Boolean descending) {
        return descending != null && descending ? Direction.DESC : Direction.ASC;
    }

    public static Order getSortOrder(String sortBy, Boolean descending)
    {
        return sortBy != null ? Order.by(sortBy)
            .with(getSortDirection(descending)) : null;
    }

    public static Pageable of(Integer page, Integer size, List<Order> orders) {
        Sort sort = Sort.by(orders);

        return (page == null || size == null) ? PageRequest.of(0, Integer.MAX_VALUE, sort)
            : PageRequest.of(page, size, sort);
    }

    public static Pageable of(Integer page, Integer size, Map<String, Boolean> sortBy) {
        List<Order> orders = new ArrayList<>();
        sortBy.forEach(
            (field, descending) -> orders.add(PageableUtil.getSortOrder(field, descending)));

        return of(page, size, orders);
    }

    public static Pageable of(Integer page, Integer size, String sortBy, Boolean descending) {
        List<Order> orders = List.of(getSortOrder(sortBy, descending));

        return of(page, size, orders);
    }
}
