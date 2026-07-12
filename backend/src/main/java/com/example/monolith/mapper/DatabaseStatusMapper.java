package com.example.monolith.mapper;

import com.example.monolith.model.DatabaseStatusRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface DatabaseStatusMapper {

    @Select("select database() as databaseName, version() as databaseVersion")
    DatabaseStatusRow selectStatus();
}
