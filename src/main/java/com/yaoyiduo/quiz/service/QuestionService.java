package com.yaoyiduo.quiz.service;

import com.yaoyiduo.quiz.model.QSBean;
import com.yaoyiduo.quiz.model.QSBeanOut;
import com.yaoyiduo.quiz.model.QSBeanOutManage;
import com.yaoyiduo.quiz.model.QSBeanPage;

import java.util.List;

public interface QuestionService {
    public int insertQuestion(QSBean qsBean);
    public boolean delQuestion(Integer id);
    public List<QSBeanOut> getQuestions();
    public QSBeanPage page(Integer page, Integer pageSize);
    public  List<QSBeanOutManage> findByName(String keyword);
}
