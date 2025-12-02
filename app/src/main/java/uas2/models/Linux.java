package uas2.models;

import uas2.models.enums.OperatingSystemName;

public class Linux extends OperatingSystem {
  private String desktopEnvironmentName;

  public Linux(String namaPemilik, OperatingSystemName name,int version, String desktopEnvorimentName) {
    super(namaPemilik, OperatingSystemName.LINUX, version);
    this.desktopEnvironmentName = desktopEnvironmentName;
  }

  public String getDesktopEnvironmentName() {
    return this.desktopEnvironmentName;
  }

  @Override
  public String getBootInfo() {
    return super.getBootInfo() + ": Desktop Environment Name " +this.desktopEnvironmentName;
  }

}
