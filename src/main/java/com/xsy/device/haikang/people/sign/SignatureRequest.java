package com.xsy.device.haikang.people.sign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 带签名request
 * @author Q1sj
 * @date 2021.6.7 9:34
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignatureRequest{
    private HttpMessage request;
    private String signature;
}
