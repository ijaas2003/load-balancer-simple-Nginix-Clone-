package com.load.load;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.load.load.ThreadManager.ThreadManager;

@SpringBootApplication
public class LoadApplication {

  public static void main(String[] args) {
    SpringApplication.run(LoadApplication.class, args);
    new ThreadManager();
    new Util().threadSpining();
  }
}
