package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.RandomResultsBeanMapper;
import www.susing.cn.doublerandomsystem.service.IRandomResultsService;

import javax.annotation.Resource;
import java.util.List;
@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class RandomResultsServiceImpl implements IRandomResultsService {
    @Resource
    private RandomResultsBeanMapper randomResultsBeanMapper;

}
