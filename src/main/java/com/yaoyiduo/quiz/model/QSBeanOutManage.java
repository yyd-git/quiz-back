package com.yaoyiduo.quiz.model;

import lombok.Data;

import java.util.List;
@Data
public class QSBeanOutManage {
    private String questionText;
    private List<String> options;
    private String answer;
}
