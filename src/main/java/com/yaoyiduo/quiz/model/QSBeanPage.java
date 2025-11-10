package com.yaoyiduo.quiz.model;

import lombok.Data;

import java.util.List;

@Data
public class QSBeanPage {
    private int total;
    private List<QSBeanOutManage> qsBeanList;
}
