package com.itxinfei.taxi.order.dao;

import org.apache.ibatis.annotations.Mapper;

import com.itxinfei.taxi.common.entity.OrderLock;

@Mapper
public interface OrderLockMapper {

    int deleteByPrimaryKey(Integer orderId);

    int insertSelective(OrderLock record);
}