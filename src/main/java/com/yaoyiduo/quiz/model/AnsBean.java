package com.yaoyiduo.quiz.model;

import lombok.Data;

@Data
public class AnsBean {
    private String text;
    private boolean correct;
    //类构造方法；
    public AnsBean(String text, boolean correct) {
        this.text = text;
        this.correct = correct;
    }
}
