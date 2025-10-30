package com.load.load;

import java.util.concurrent.ThreadFactory;

import com.load.load.Machines.Machines;
import com.load.load.ThreadManager.Consumer;
import com.load.load.ThreadManager.ThreadManager;

public class Util {

  public static Worker worker1 = new Worker();
  public static Worker worker2 = new Worker();
  public static Worker worker3 = new Worker();

  public void threadSpining() {
    // Runs APP_SERVER1
    ThreadManager.appServer.submit(worker1);
    System.out.println("APP_SERVER1 started...");

    // Runs APP_SERVER2
    ThreadManager.appServer.submit(worker2);
    System.out.println("APP_SERVER2 started...");

    // Runs APP_SERVER3
    ThreadManager.appServer.submit(worker3);
    System.out.println("APP_SERVER3 started...");

    // Runs Consumer
    ThreadManager.threadPoolExecutor.execute(new Consumer());
    System.out.println("Consumer started.....");
  }

  public static ThreadFactory threadFactory(String type) {
    ThreadFactory factory = new ThreadFactory() {
      int app_server = 1;

      @Override
      public Thread newThread(Runnable r) {
        Thread thread = new Thread(r);
        thread.setName((type == "MACHINE" ? "APP_SERVER" : "APPLICATION_THREAD") + app_server++);
        return thread;
      }
    };
    return factory;
  }

public static Machines getMachine(int servers) {
    Machines machines = null;
    if (servers % 3 == 0) {
      machines = Machines.APP_SERVER_1;
    } else if (servers % 3 == 1) {
      machines = Machines.APP_SERVER_2;
    } else if (servers % 3 == 2) {
      machines = Machines.APP_SERVER_3;
    }
    return machines;
  }
}
