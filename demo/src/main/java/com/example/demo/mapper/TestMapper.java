package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper // "나 MyBatis 매퍼야!" 라고 스프링에게 알려주는 마법의 단어
public interface TestMapper {
    // XML에 있는 쿼리를 실행하고 그 결과(문자열)를 가져올 메서드
    String getOracleTime();
}