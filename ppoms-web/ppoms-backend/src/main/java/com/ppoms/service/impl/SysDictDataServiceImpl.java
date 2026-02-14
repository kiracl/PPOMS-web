package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.SysDictData;
import com.ppoms.mapper.SysDictDataMapper;
import com.ppoms.service.ISysDictDataService;
import org.springframework.stereotype.Service;

@Service
public class SysDictDataServiceImpl extends ServiceImpl<SysDictDataMapper, SysDictData> implements ISysDictDataService {
}
