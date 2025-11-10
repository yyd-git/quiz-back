package com.yaoyiduo.quiz.controller;

import com.yaoyiduo.quiz.model.Result;
import com.yaoyiduo.quiz.model.SimpleUser;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //表示当前类为请求处理类；
public class HelloController {

    @RequestMapping("/hello") //表示如果接收到浏览器的/hello请求，就执行下面的hello()方法；
//    public String hello() {
//        System.out.println("hello");
//        return "Hello World";
//    }
    public Result hello() {
        System.out.println("hello");
        return Result.success("hello");
    }

    @RequestMapping("/simpleParam") //表示如果接收到浏览器的/simpleParam，就执行下面的getParam()方法；
//    public String getParam(String name, Integer age) {
//        System.out.println(name+":"+age);
//        return "ok";
//    }
    public Result simpleParm(){
        System.out.println("simpleParam");
        return Result.success();
    }

    @RequestMapping("/simpleUser") //表示如果接收到浏览器的/simpleUser，就执行下面的getUser()方法；
    public String getUser(SimpleUser user) {
        System.out.println(user);
        return "ok";
    }


}