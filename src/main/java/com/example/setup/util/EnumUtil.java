package com.example.setup.util;

import com.example.setup.constant.Role;

import java.util.Arrays;
import java.util.stream.Collectors;

public  class EnumUtil {
    public static final String ROLE_EXAMPLE = "CUSTOMER | ADMIN | STAFF";


    public static   final String EnumToString(Class<? extends Enum<?>> enumClass) {
        return Arrays.stream(enumClass.getEnumConstants())
                .map(Enum::name)
                .collect(Collectors.joining(" | "));
    }

}
