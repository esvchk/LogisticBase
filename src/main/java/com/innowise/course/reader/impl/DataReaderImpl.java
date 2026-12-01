package com.innowise.course.reader.impl;

import com.innowise.course.exception.AppException;
import com.innowise.course.reader.DataReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.List;


public class DataReaderImpl implements DataReader {

    private final Logger logger = LogManager.getLogger(DataReaderImpl.class);

    @Override
    public List<String> readFile(Path path) throws AppException {
        try {
            return Files.readAllLines(path);
        } catch (IOException e) {
            logger.error("Invalid path or file");
            throw new AppException("File cannot read",e);
        }
    }


}
