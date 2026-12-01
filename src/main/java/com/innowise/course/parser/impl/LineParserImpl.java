package com.innowise.course.parser.impl;


import com.innowise.course.model.Product;
import com.innowise.course.model.ProductType;
import com.innowise.course.model.Truck;
import com.innowise.course.parser.LineParser;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class LineParserImpl implements LineParser {
    @Override
    public List<Truck> parseLines(List<String> lines) {
        String data = String.join("\n",lines);
        Scanner scanner = new Scanner(data);
        List<Truck> truckList = new ArrayList<>();
        while(scanner.hasNextLine()){
            String truck = scanner.nextLine();
            String[] truckData = truck.split(";");
            String name = truckData[0];
            String products = truckData[1];
            String type = truckData[2];
            List<Product> productList = parseProducts(products,type);
            truckList.add(new Truck(name,productList,false));
        }
        return truckList;
    }

    @Override
    public List<Product> parseProducts(String products,String type) {
        String[] productArray = products.split(",");
        List<Product> productList = new ArrayList<>();
        for (String product : productArray){
            productList.add(new Product(product,ProductType.valueOf(type)));
        }
        return productList;
    }


}
