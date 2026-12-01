package com.innowise.course;


import com.innowise.course.exception.AppException;
import com.innowise.course.model.Truck;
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
        List<String> data = dataReader.read(Path.of("D:\\courses\\project\\LogisticBase\\.idea\\init.txt"));
        System.out.println(lineParser.parseLines(data));
    }
}
