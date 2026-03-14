package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class Zipcodes {
    private final List<Zipcode> list = new ArrayList<>();

    public Zipcodes(){
        for (String[] code : codes) {
            list.add(new Zipcode(code[0], code[1]));
        }
    }

    private static final String[][] codes = {
            {"04001", "Aïn Beïda"},
            {"25000", "Constantine"},
            {"16000", "Algiers"},
            {"199406", "Saint Petersburg"},
            {"101000", "Moscow"},
            {"603022", "Nizhny Novgorod"},
            {"420014", "Kazan"}
    };

    public List<Zipcode> search(String code, String city){
        String lowerCity = city.toLowerCase();
        List<Zipcode> result = new ArrayList<>();
        for(Zipcode zip : list) {
            if (!code.isEmpty() && zip.getCode().startsWith(code))
                result.add(zip);
            else if (!city.isEmpty() && zip.getCity().toLowerCase().startsWith(lowerCity)) {
                result.add(zip);
            }
        }
        return result;
    }

    public List<Zipcode> getList() {
        return list;
    }
}
