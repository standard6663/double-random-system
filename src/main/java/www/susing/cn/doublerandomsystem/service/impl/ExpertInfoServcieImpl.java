package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.ExpertInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IExpertInfoServcie;
import www.susing.cn.doublerandomsystem.util.PageBean;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class ExpertInfoServcieImpl implements IExpertInfoServcie {
    @Resource
    private IExpertInfoServcie iExpertInfoServcie;
    @Resource
    private ExpertInfoBeanMapper expertInfoBeanMapper;
    @Override
    public int deleteByPrimaryKey(String expertId) {
        return expertInfoBeanMapper.deleteByPrimaryKey(expertId);
    }

    @Override
    public int insert(ExpertInfoBean record) {
        return expertInfoBeanMapper.insert(record);
    }

    @Override
    public int insertSelective(ExpertInfoBean record) {
        return expertInfoBeanMapper.insertSelective(record);
    }

    @Override
    public ExpertInfoBean selectByPrimaryKey(String expertId) {
        return expertInfoBeanMapper.selectByPrimaryKey(expertId);
    }

    @Override
    public int updateByPrimaryKeySelective(ExpertInfoBean record) {
        return expertInfoBeanMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(ExpertInfoBean record) {
        return expertInfoBeanMapper.updateByPrimaryKey(record);
    }
    /**
     * 通过任务id查询专家
     *@param taskId 任务ID
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    @Override
    public List<ExpertInfoBean> selectByTaskId(String taskId) {
        return expertInfoBeanMapper.selectByTaskId(taskId);
    }

    /**
     * 通过任务id查询专家
     *@param taskId 任务ID
     *@param count  随机数
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    @Override
    public List<ExpertInfoBean> selectSjZjByTaskId(String taskId, Integer count) {
        return expertInfoBeanMapper.selectSjZjByTaskId(taskId,count);
    }

    /**
     * 通过专家ID集合查询专家
     *@param expertInfoIdList 任务ID
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    @Override
    public List<ExpertInfoBean> selectByExpertIdList(List<String> expertInfoIdList) {
        return expertInfoBeanMapper.selectByExpertIdList(expertInfoIdList);
    }

    /**
     * 通过专家集合和任务ID插入专家
     *@param expertInfoBeanList 专家集合
     *@param taskIdByZj 任务ID
     *@date  2019-08-05
     */
    @Override
    public void insertExpertInfoBean(List<ExpertInfoBean> expertInfoBeanList, String taskIdByZj) {
        expertInfoBeanList.forEach(expertInfoBean -> {
            ExpertInfoBean newExpertInfoBean=new ExpertInfoBean();
            newExpertInfoBean.setExpertId(UUID.randomUUID().toString());
            newExpertInfoBean.setOldExpertId(expertInfoBean.getExpertId());
            newExpertInfoBean.setExpertName(expertInfoBean.getExpertName());
            newExpertInfoBean.setExpertUnitname(expertInfoBean.getExpertUnitname());
            newExpertInfoBean.setExpertType(expertInfoBean.getExpertType());
            newExpertInfoBean.setTaskId(taskIdByZj);
            newExpertInfoBean.setCreateDate(new Date());
            newExpertInfoBean.setUsageState((short)1);
            iExpertInfoServcie.insertSelective(newExpertInfoBean);
        });

    }
    /**
     * 通过专家集合ID分页
     *@param zjIdList 专家集合
     *@param page 当前页
     *@param size  每页大小
     *@date  2019-08-15
     *@return List<ExpertInfoBean>
     */
    @Override
    public List<ExpertInfoBean> selectExpertInfoBeanByzjIdListFy(List<String> zjIdList, int page, int size,int total) {
        PageBean pageBean = new PageBean(page,size,total);
        return expertInfoBeanMapper.selectExpertInfoBeanByzjIdListFy(zjIdList,pageBean);
    }

    @Override
    public int selectCountExpertInfoBeanByzjIdListFy(List<String> zjIdList) {
        return expertInfoBeanMapper.selectCountExpertInfoBeanByzjIdListFy(zjIdList);
    }
}
