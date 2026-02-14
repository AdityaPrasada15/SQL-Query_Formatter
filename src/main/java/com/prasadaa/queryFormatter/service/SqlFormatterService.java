package com.prasadaa.queryFormatter.service;

import com.prasadaa.queryFormatter.exception.InvalidSQLException;

import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.springframework.stereotype.Service;

@Service
public class SqlFormatterService {

    public String format(String sql) {
        try{
            Statement statement = CCJSqlParserUtil.parse(sql);
            return statement.toString();//default format
        }catch (Exception e){
            throw new InvalidSQLException("Invalid SQL");
        }
    }

    public String reformat(String sql) {
        try{
            Statement statement = CCJSqlParserUtil.parse(sql);
            return statement.toString().replaceAll("\\s+", " ").trim();
        }catch (Exception e){
            throw new InvalidSQLException("Invalid SQL");
        }
    }
}
