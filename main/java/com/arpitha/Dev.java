package com.arpitha;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

public class Dev implements InitializingBean, DisposableBean {
private Laptop laptop;

  public Dev(Laptop laptop){
      System.out.println("The Dev constructor");
  }

  /*@PostConstruct
  public void init(){
      System.out.println("Post construct");
  }*/

    /*@PreDestroy
    public void destro(){
    System.out.println("Pre destroy");
     */

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("After properties set");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Destroy");
    }
}
