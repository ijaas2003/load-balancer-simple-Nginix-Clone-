package com.load.load.Controller;

import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.load.load.Algorithm.Algorithm;
import com.load.load.Algorithm.AlgorithmConstants;
import com.load.load.ThreadManager.ThreadManager;

@RestController
public class LoadBalancerController {

  @RequestMapping("/")
  public Map<String, Object> postMapping(@RequestBody Map<String, Object> req) {
    Future<?> future = ThreadManager.threadPoolExecutor
        .submit(new Algorithm(req, AlgorithmConstants.CONSISTENT_HASHING));
    try {
      future.get();
    } catch (InterruptedException e) {
      System.out.println(e);
    } catch (ExecutionException e) {
      System.out.println(e);
    }
    return req;
  }
}
