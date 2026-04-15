package uts;

public class tabung {

    private double radius , tinggi;
    double volumeTabung;
    double luasL;

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getradius() {
        return radius;

    }
       public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double getTinggi() {
        return tinggi;

    }
      
    public void setluasLingkaran (){
        this.luasL = 3.14 * radius * radius;
    }
    public double getluasLingkaran (){
        return luasL;
    }
    
    
    public void setVolumeTabung(){
        this.volumeTabung = this.luasL * this.tinggi ;
    }
    public double getvolumeTabung (){
        return volumeTabung;
    }
    
}
