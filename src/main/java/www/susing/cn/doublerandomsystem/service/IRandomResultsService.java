package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

import java.util.List;

public interface IRandomResultsService {
    void insertQyEntInfoBean(List<QyEntInfoBean> qyEntInfoBeanSjList,String taskId);
    void insertOrgZjUserBean(List<OrgZjUserBean> orgZjSjUserBeanList, String taskId);

    List<QyEntInfoBean> selectQyByTaskId(String taskId);
}
