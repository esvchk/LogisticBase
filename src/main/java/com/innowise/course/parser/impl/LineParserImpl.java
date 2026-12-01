package com.innowise.course.parser.impl;


import com.innowise.course.model.Product;
import com.innowise.course.model.ProductType;
import com.innowise.course.model.Truck;
import com.innowise.course.parser.LineParser;

import java.util.*;


public class LineParserImpl implements LineParser {
    @Override
    public List<Truck> parseLines(List<String> lines) {
        String data = String.join("\n",lines);
        Scanner scanner = new Scanner(data);
        List<Truck> truckList = new ArrayList<>();
        while(scanner.hasNextLine()){
            String truckLine = scanner.nextLine();
            String[] truckData = truckLine.split(";");
            String name = truckData[0];
            if (truckData.length != 1) {
                String products = truckData[1];
                String type = truckData[2];
                List<Product> productList = parseProducts(products,type);
                truckList.add(new Truck(name,productList));
            } else
                truckList.add(new Truck(name,Collections.emptyList()));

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

    @Override
    public List<Product> parseProductsForLoad(List<String> products) {
        String productLine = String.join("\n",products);
        Scanner scanner = new Scanner(productLine);
        List<Product> productsForLoad = new ArrayList<>();
        while (scanner.hasNextLine()){
            String product = scanner.nextLine();
            String[] nameType = product.split(";");
            String name = nameType[0];
            String type = nameType[1];
            productsForLoad.add(new Product(name,ProductType.valueOf(type)));
        }
        return productsForLoad;
    }


}
