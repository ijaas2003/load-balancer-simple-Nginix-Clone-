package com.load.load;

import java.util.Map;

import com.load.load.Machines.Machines;

public class Event {
  private Map<String, Object> data;
  private Machines machines;

  public Event(Map<String, Object> data, Machines machines) {
    this.data = data;
    this.machines = machines;
  }

  public Machines getMachines() {
    return machines;
  }

  public Map<String, Object> data() {
    return this.data;
  }
}
