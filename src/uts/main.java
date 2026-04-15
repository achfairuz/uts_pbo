/*
 * To change this license header,tabung choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uts;

public class main {

    public static void main(String[] args) {
        tabung tbg = new tabung();

        tbg.setRadius(10);
        tbg.setTinggi(20);
        tbg.setluasLingkaran();
        tbg.setVolumeTabung();
        System.out.println("Luas Lingkaran = " + tbg.getluasLingkaran());
        System.out.println("Volume nya : " + tbg.getvolumeTabung());
    }
}
