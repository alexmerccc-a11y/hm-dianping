package com.hmdp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;

@SpringBootTest
public class test01 {

    @Test
    void test01(){
        String a="123";
        String b=new String("123");
        if(a==b){
            System.out.println("a==b");
        }else {
            System.out.println("a!=b");
        }

        ArrayList<Object> objects = new ArrayList<>();

    }

}
