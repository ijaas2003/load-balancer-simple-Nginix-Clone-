package com.load.load;

import java.util.Map;
import java.util.concurrent.Callable;

public class Worker implements Callable<String> {

  protected Map<String, Object> data;
  protected boolean status;
  protected Map<String, Object> result;

  public Worker() {
  }

  public void assignWork(Map<String, Object> data) {
    this.data = data;
  }

  public boolean getStatus() {
    return this.status;
  }

  public Map<String, Object> getResult() {
    return this.result;
  }

  @Override
  public String call() {
    while (true) {
      if (data != null) {
        System.out.println("Got Data Machine execution starts");
        System.out.println("processsing.....");
        // Thread sleep:::::
        try {
          Thread.sleep(500);
        } catch (InterruptedException e) {
          System.out.println("InterruptedException Machine stopped");
        }
        this.result = data;
        this.status = true;
        data = null;
        // Process anything
        System.out.println(Thread.currentThread().getName());
        System.out.println("Process completed");
      }
    }
  }
}
