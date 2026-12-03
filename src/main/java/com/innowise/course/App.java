package com.innowise.course;


import com.innowise.course.exception.AppException;
import com.innowise.course.model.Base;
import com.innowise.course.model.Truck;
import com.innowise.course.model.TruckQueue;
import com.innowise.course.parser.LineParser;
import com.innowise.course.parser.impl.LineParserImpl;
import com.innowise.course.reader.impl.DataReaderImpl;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class App {
    public static void main( String[] args ) throws InterruptedException, AppException {
        DataReaderImpl dataReader = new DataReaderImpl();
        LineParser lineParser = new LineParserImpl();

        List<String> data = dataReader.readFile(Path.of("D:\\courses\\project\\LogisticBase\\.idea\\initData.txt"));
        List<String> productsForLoad = dataReader.readFile(Path.of("D:\\courses\\project\\LogisticBase\\.idea\\storage.txt"));

        Base.getInstance().init(lineParser,productsForLoad);

        List<Truck> trucks = lineParser.parseLines(data);
        for (Truck truck : trucks){
            truck.start();
        }
        for (Truck truck : trucks){
            truck.join();
        }


    }
}
