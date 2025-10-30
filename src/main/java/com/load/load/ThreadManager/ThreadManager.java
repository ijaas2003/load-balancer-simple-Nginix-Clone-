package com.load.load.ThreadManager;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

import com.load.load.Util;

public class ThreadManager {
  public static ThreadPoolExecutor appServer = (ThreadPoolExecutor) Executors.newFixedThreadPool(3,
      Util.threadFactory("MACHINE"));
  public static ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) Executors.newFixedThreadPool(10,
      Util.threadFactory("worker"));

}
