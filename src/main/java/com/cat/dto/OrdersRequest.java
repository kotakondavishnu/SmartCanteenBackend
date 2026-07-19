package com.cat.dto;


import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdersRequest {

    private String studentName;

    private String mobile;

    private Integer total;

    private List<ItemRequest> items;

}
