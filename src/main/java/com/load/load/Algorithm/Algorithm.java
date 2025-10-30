package com.load.load.Algorithm;


import java.util.Map;
import com.load.load.Event;
import com.load.load.Util;
import com.load.load.Machines.Machines;
import com.load.load.ThreadManager.Store;

public class Algorithm implements AlgorithmAPI, Runnable {

  protected AlgorithmConstants algorithmConstants;
  protected Map<String, Object> data;

  public Algorithm(Map<String, Object> data, AlgorithmConstants algorithmConstants) {
    this.algorithmConstants = algorithmConstants;
    this.data = data;
  }

  @Override
  @SuppressWarnings("unchecked")
  public void consistentHashing(Map<String, Object> data) {
    String userId = (String) data.getOrDefault("userId", "");
    Map<String, Object> bodyData =  (Map<String, Object>) data.getOrDefault("data", Map.of());
    
    int servers = Integer.parseInt(userId) % 3;
    Machines machine = Util.getMachine(servers);

    Event newEvent = new Event(bodyData, machine);
    Store.taskQueue.add(newEvent);
  }

  @Override
  public void run() {
    switch (algorithmConstants) {
      case CONSISTENT_HASHING:
        consistentHashing(data);
        break;
      case ROUND_ROBIN:
        break;
      default:
        break;
    }
  }
}
