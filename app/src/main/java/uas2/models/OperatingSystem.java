package uas2.models;

import uas2.models.enums.OperatingSystemName;

public class OperatingSystem extends Device{
  private OperatingSystemName name;
  private int version;

  public OperatingSystem(String namaPemilik, OperatingSystemName name, int version) {
    super(namaPemilik, name, version);
    this.name = name;
    this.version = version;
  }

  public int getVersion() {
    return this.version;
  }

  public OperatingSystemName getName() {
    return this.name;
  }
  
  public String getBootInfo() {
    return this.name +" booted " + ": Booting " + this.version;
  };

  
}
