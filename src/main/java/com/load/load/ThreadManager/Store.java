package com.load.load.ThreadManager;

import java.util.concurrent.LinkedBlockingQueue;

import com.load.load.Event;

public class Store {
  public static LinkedBlockingQueue<Event> taskQueue = new LinkedBlockingQueue<Event>();
}
