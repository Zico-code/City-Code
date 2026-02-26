package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class Zipcodes {
    private List<Zipcode> list = new ArrayList<>();

    public Zipcodes(){
        for(int i=0; i<codes.length; i++){
            list.add(new Zipcode(codes[i][0], codes[i][1]));

        }

    }

    private static String[][] codes = {
            {"04001", "Aïn Beïda"},
            {"25000", "Constantine"},
            {"16000", "Algiers"},
            {"199406", "Saint Petersburg"},
            {"101000", "Moscow"},
            {"603022", "Nizhny Novgorod"},
            {"420014", "Kazan"}
    };

    public List<Zipcode> getList() {
        return list;
    }
}
