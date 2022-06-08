package com.xsy.device.haikang.people.sign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * http报文
 * @author Q1sj
 * @date 2021.6.7 9:34
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HttpMessage {
    private Head head;
    private Map<String, Object> body;
}
