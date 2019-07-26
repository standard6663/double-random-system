package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

import java.util.List;

public interface IRandomResultsService {
    void insert(List<QyEntInfoBean> qyEntInfoBeanSjList,String taskId);

}
