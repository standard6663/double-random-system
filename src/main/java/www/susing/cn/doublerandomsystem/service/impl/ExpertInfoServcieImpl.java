package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.ExpertInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IExpertInfoServcie;

import javax.annotation.Resource;
import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class ExpertInfoServcieImpl implements IExpertInfoServcie {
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
}
