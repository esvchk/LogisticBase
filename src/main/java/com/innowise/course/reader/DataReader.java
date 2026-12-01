package com.innowise.course.reader;

import com.innowise.course.exception.AppException;

import java.nio.file.Path;
import java.util.List;

public interface DataReader {
    List<String> readFile(Path path) throws AppException;

}
