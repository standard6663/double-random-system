package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.RandomResultsBeanMapper;
import www.susing.cn.doublerandomsystem.service.IRandomResultsService;
import www.susing.cn.doublerandomsystem.util.DateUtil;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class RandomResultsServiceImpl implements IRandomResultsService {
    @Resource
    private RandomResultsBeanMapper randomResultsBeanMapper;





    @Override
    public void insertQyEntInfoBean(List<QyEntInfoBean> qyEntInfoBeanSjList, String taskId) {
        qyEntInfoBeanSjList.forEach(qyEntInfoBean -> {
            RandomResultsBean randomResultsBean=new RandomResultsBean();
            randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
            randomResultsBean.setTaskId(taskId);
            randomResultsBean.setCreateDate(DateUtil.getNowPreciseToSecond());
            randomResultsBean.setType((short)1);
            randomResultsBean.setRelateId(qyEntInfoBean.getId());
            randomResultsBean.setUsageState((short)1);
            randomResultsBeanMapper.insert(randomResultsBean);

        });

    }

    @Override
    public void insertOrgZjUserBean(List<OrgZjUserBean> orgZjSjUserBeanList, String taskId) {
        orgZjSjUserBeanList.forEach(qyEntInfoBean -> {
            RandomResultsBean randomResultsBean=new RandomResultsBean();
            randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
            randomResultsBean.setTaskId(taskId);
            randomResultsBean.setCreateDate(DateUtil.getNowPreciseToSecond());
            randomResultsBean.setType((short)2);
            randomResultsBean.setRelateId(qyEntInfoBean.getId());
            randomResultsBean.setUsageState((short)1);
            randomResultsBeanMapper.insert(randomResultsBean);
        });

    }

    @Override
    public List<RandomResultsBean> selectByTaskId(String taskId) {
        return randomResultsBeanMapper.selectByTaskId(taskId);
    }
}
