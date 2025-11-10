package com.yaoyiduo.quiz.service;

import com.yaoyiduo.quiz.mapper.QuestionMapper;
import com.yaoyiduo.quiz.model.*;
import com.yaoyiduo.quiz.utils.Tools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionMapper questionMapper;

    @Override
    public int insertQuestion(QSBean qsBean) {
        String ans = qsBean.getAnswer();
        if (ans == null || !List.of("a", "b", "c", "d").contains(ans.toLowerCase())) {
            throw new IllegalArgumentException("Answer must be one of: a, b, c, or d");
        }

        Question q = new Question();
        q.setQuestionText(qsBean.getQuestion());

        q.setAnswer1Text(qsBean.getOptiona());
        q.setAnswer1Correct("a".equalsIgnoreCase(ans));

        q.setAnswer2Text(qsBean.getOptionb());
        q.setAnswer2Correct("b".equalsIgnoreCase(ans));

        q.setAnswer3Text(qsBean.getOptionc());
        q.setAnswer3Correct("c".equalsIgnoreCase(ans));

        q.setAnswer4Text(qsBean.getOptiond());
        q.setAnswer4Correct("d".equalsIgnoreCase(ans));

        q.setIsDelete(0);
        q.setCreateTime(new Date());
        q.setUpdateTime(new Date());

        return questionMapper.insertQuestion(q);
    }

    @Override
    public boolean delQuestion(Integer id) {
        int result = questionMapper.delQuestionById(id);
        return result > 0;
    }

    @Override
    public List<QSBeanOut> getQuestions() {
        List<Question> questionList = questionMapper.getQuestions();
        return Tools.convertToQSBeanList(questionList);
    }

    @Override
    public QSBeanPage page(Integer page, Integer pageSize) {
        int total = questionMapper.count();
        int start = (page - 1) * pageSize;

        List<Question> questionList = questionMapper.page(start, pageSize);
        List<QSBeanOutManage> qsBeanOutManageList = Tools.convertToQSBeanManageList(questionList);

        QSBeanPage qsBeanPage = new QSBeanPage();
        qsBeanPage.setTotal(total);
        qsBeanPage.setQsBeanList(qsBeanOutManageList);

        return qsBeanPage;
    }

    public  List<QSBeanOutManage> findByName(String keyword){
        List<Question> questionList=questionMapper.findByName(keyword);

        List<QSBeanOutManage>qsBeanOutManage = Tools.convertToQSBeanManageList(questionList);
        return qsBeanOutManage;
    }
}
