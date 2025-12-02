package uas2.models;

import uas2.models.enums.OperatingSystemName;

public abstract class Device  {
    String namaPemilik;
    OperatingSystemName objekName;

    public Device(String namaPemilik, OperatingSystemName name, int version ){
        this.namaPemilik = namaPemilik;
        this.objekName = objekName;
    }

    public String getNamaPemilik(){
        return this.namaPemilik;
    }

    public OperatingSystemName getOperatingSystemName(){
        return this.objekName;
    }


    public String getBootInfo(){
        return this.namaPemilik + " booted : Booting " + this.objekName;
    }
}
