package com.innowise.course;


import com.innowise.course.exception.AppException;
import com.innowise.course.model.Truck;
import com.innowise.course.model.TruckQueue;
import com.innowise.course.parser.LineParser;
import com.innowise.course.parser.impl.LineParserImpl;
import com.innowise.course.reader.impl.DataReaderImpl;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class App {
    public static void main( String[] args ) throws InterruptedException, AppException {
        DataReaderImpl dataReader = new DataReaderImpl();
        LineParser lineParser = new LineParserImpl();
        TruckQueue truckQueue = new TruckQueue();
        List<String> data = dataReader.read(Path.of("D:\\courses\\project\\LogisticBase\\.idea\\init.txt"));

       for (Truck truck : lineParser.parseLines(data)){
           truckQueue.arrive(truck);
       }
        System.out.println(truckQueue);
    }
}
