package com.monge02.table_siuuuu.repository.mybatis;

import com.monge02.table_siuuuu.Domain.Item;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TableMapper {

    @Insert("INSERT INTO item (item_id, item_name, item_price, item_category) " +
            "VALUES (#{id}, #{name}, #{price}, #{category})")
    void insert(Item item);
}
