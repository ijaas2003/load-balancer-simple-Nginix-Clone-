package com.load.load.ThreadManager;

import java.util.Map;

import com.load.load.Event;
import com.load.load.Util;

public class Consumer implements Runnable {
  public void run() {
    while (true) {
      try {
        Event incomingEvent = Store.taskQueue.take();
        Map<String, Object>  bodyData = incomingEvent.data();
        switch (incomingEvent.getMachines()) {
          case APP_SERVER_1:

            Util.worker1.assignWork(bodyData);
            break;
          case APP_SERVER_2:
            Util.worker2.assignWork(bodyData);
            break;
          case APP_SERVER_3:
            Util.worker3.assignWork(bodyData);
            break;
          default:
            break;
        }
      } catch (InterruptedException e) {
        System.out.println("InterruptedException");
      }
    }
  }
}
