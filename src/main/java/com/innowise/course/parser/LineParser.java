package com.innowise.course.parser;

import com.innowise.course.model.Product;
import com.innowise.course.model.Truck;

import java.util.List;

public interface LineParser {
    List<Truck> parseLines(List<String> lines);
    List<Product> parseProducts(String products,String type);
    List<Product> parseProductsForLoad(List<String> products);
}
