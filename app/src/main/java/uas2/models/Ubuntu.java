package uas2.models;

import uas2.models.enums.OperatingSystemName;


public class Ubuntu extends Linux {

  public Ubuntu(String namaPemilik, OperatingSystemName name, int version) {
    super(namaPemilik, OperatingSystemName.UBUNTU, version, "Gnome");
  }

  @Override
  public String getBootInfo() {
    return "Ususbuntu " + super.getBootInfo();
  }


}
