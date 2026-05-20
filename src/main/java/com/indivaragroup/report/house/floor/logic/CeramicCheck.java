package com.indivaragroup.report.house.floor.logic;

import com.indivaragroup.report.house.floor.dto.Ceramic;

public class CeramicCheck {
    public void checkType(){
        Ceramic ceramic = new Ceramic();
        ceramic.setNameCeramic("MARMER");

        if(ceramic.getNameCeramic().equals("MARMER")){
            System.out.println("ini betul marmer");
        } else {
            System.out.println("ini bukan marmer");
        }
    }
}
