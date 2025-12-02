package uas2.controllers;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

import uas2.models.enums.OperatingSystemName;
import uas2.models.OperatingSystem;
import uas2.models.Linux;
import uas2.models.Windows;
import uas2.models.Ubuntu;
import uas2.models.Fedora;

public class DeviceController {
  List<OperatingSystem> devices;

  public DeviceController() {
    this.devices = new ArrayList<>();
  }

  // linux
  public void addDevice(String namaPemilik, OperatingSystemName name, int version) {
    this.devices.add(new Linux(namaPemilik, name, version, "Gnome"));
  }

  public void sortByOs() {
    this.devices.sort(new Comparator<OperatingSystem>() {
      @Override
      public int compare(OperatingSystem o1, OperatingSystem o2) {
        return o1.getOperatingSystemName() - o2.getOperatingSystemName();
      }
    });
  }

  public List<OperatingSystem> getAll() {
    return this.devices;
  }

}
