package uas2.views;

import java.util.List;

import uas2.utils.CLIUtil;
import uas2.controllers.DeviceController;
import uas2.models.enums.OperatingSystemName;
import uas2.models.Device;
import uas2.models.OperatingSystem;

public class DeviceView {
  private DeviceController deviceController;


  public void render() {
    this.printMenu();
    int menu = CLIUtil.getInt();
    while (menu != 0) {
      switch (menu) {
        case 1:
          this.handleTambahDevice();
          break;
        case 2:
          this.handlePrintDevice();
          break;
        case 3:
          this.handleSortDevice();
          break;
        case 0:
          return;
      }
      this.printMenu();
      menu = CLIUtil.getInt();
    }
  }

  private void printMenu() {
    System.out.println("Menu:");
    System.out.println("1. Tambah Device");
    System.out.println("2. Tampilkan semua Device");
    System.out.println("3. Tampilkan semua device berdasarkan OS");
    System.out.println("0. Keluar");
  }

  private void handleTambahDevice() {
    CLIUtil.getString();
    String namaPemilik = CLIUtil.askForString("Masukkan nama: ");
    int tipe = CLIUtil.askForInt("Pilih Os: 1 = Windows, 2 = Linux, 3 = Ubuntu, 4 = Fedora");
    if (tipe > 4 || tipe < 1) {
      System.out.println("Hiyah gk ada dipilihan");
      return;
    }
    switch (tipe) {
      case 1:
        int versionIndex = CLIUtil.askForInt("Version: ");
        this.deviceController.addDevice(namaPemilik, OperatingSystemName.WINDOWS, versionIndex);
          return;
    }
  }

  private void handlePrintDevice() {
    List<OperatingSystem> objects = this.deviceController.getAll();
    for (Device device : objects) {
      System.out.println(device.getBootInfo());
    }
  }

  private void handleSortDevice() {
    this.deviceController.sortByOs();
    System.out.println("Kendaraan telah diurutkan");
  }
}

