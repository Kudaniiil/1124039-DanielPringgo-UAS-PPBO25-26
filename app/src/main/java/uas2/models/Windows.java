package uas2.models;

import uas2.models.enums.OperatingSystemName;


public class Windows extends OperatingSystem {

  public Windows(String namaPemilik, OperatingSystemName name, int version) {
    super(namaPemilik, OperatingSystemName.WINDOWS, version);
  }


  @Override
  public String getBootInfo() {
    return "Windows "+ super.getBootInfo();
  }

}
