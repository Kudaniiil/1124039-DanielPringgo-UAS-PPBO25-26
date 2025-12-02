package uas2.models;

import uas2.models.enums.OperatingSystemName;

public class Fedora extends Linux {

    public Fedora(String namaPemilik, OperatingSystemName name, int version) {
        super(namaPemilik, OperatingSystemName.FEDORA, version, "Gnome");
    }

    @Override
    public String getBootInfo() {
        return "Fedora " + super.getBootInfo();
    }

}
