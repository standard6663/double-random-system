package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.EntInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IEntInfoService;

import javax.annotation.Resource;
import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class EntInfoServiceImpl implements IEntInfoService{

    @Resource
    private EntInfoBeanMapper entInfoBeanMapper;
    @Override
    public int deleteByPrimaryKey(String entId) {
        return entInfoBeanMapper.deleteByPrimaryKey(entId);
    }

    @Override
    public int insert(EntInfoBean record) {
        return entInfoBeanMapper.insert(record);
    }

    @Override
    public int insertSelective(EntInfoBean record) {
        return entInfoBeanMapper.insertSelective(record);
    }

    @Override
    public EntInfoBean selectByPrimaryKey(String entId) {
        return entInfoBeanMapper.selectByPrimaryKey(entId);
    }

    @Override
    public int updateByPrimaryKeySelective(EntInfoBean record) {
        return entInfoBeanMapper.updateByPrimaryKeySelective(record);
    }


    @Override
    public int updateByPrimaryKey(EntInfoBean record) {
        return entInfoBeanMapper.updateByPrimaryKey(record);
    }
    /**
     * 通过任务id查询企业信息
     *@param taskId 任务Id
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    @Override
    public List<EntInfoBean> selectByTaskId(String taskId) {
        return entInfoBeanMapper.selectByTaskId(taskId);
    }

    /**
     * 通过任务id查询随机企业信息
     *@param taskId 任务Id
     *@param  count 随机数量
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    @Override
    public List<EntInfoBean> selectSjQyByTaskId(String taskId, Integer count) {
        return entInfoBeanMapper.selectSjQyByTaskId(taskId,count);
    }

    /**
     * 通过任务id查询企业信息
     *@param entInfoIdList 企业ID集合
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    @Override
    public List<EntInfoBean> selectByEntIdList(List<String> entInfoIdList) {
        return entInfoBeanMapper.selectByEntIdList(entInfoIdList);
    }
}
