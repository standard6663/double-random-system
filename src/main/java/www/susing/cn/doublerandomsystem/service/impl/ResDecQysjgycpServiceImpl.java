package www.susing.cn.doublerandomsystem.service.impl;
import com.susing.hbxzjdjcgzt.service.IResDecQysjgycpService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.ResDecQysjgycpBeanMapper;

import javax.annotation.Resource;

@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class ResDecQysjgycpServiceImpl  implements IResDecQysjgycpService{
    @Resource
    private ResDecQysjgycpBeanMapper resDecQysjgycpBeanMapper;

}
