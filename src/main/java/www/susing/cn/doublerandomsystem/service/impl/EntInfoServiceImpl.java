package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.EntInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IEntInfoService;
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
public class EntInfoServiceImpl implements IEntInfoService{

    @Resource
    private  IEntInfoService iEntInfoService;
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

    /**
     * 通过任务ID和企业集合插入数据到数据库
     *@param entInfoBeanList 企业ID集合
     *@param taskIdByqy 任务ID
     * @date  2019-08-05
     */
    @Override
    public void insertEntInfoBean(List<EntInfoBean> entInfoBeanList, String taskIdByqy) {
            entInfoBeanList.forEach(entInfoBean -> {
                EntInfoBean newEntInfoBean=new EntInfoBean();
                newEntInfoBean.setCreateDate(new Date());
                newEntInfoBean.setEntId(UUID.randomUUID().toString());
                newEntInfoBean.setOldEntId(entInfoBean.getEntId());
                newEntInfoBean.setEntName(entInfoBean.getEntName());
                newEntInfoBean.setEntAddress(entInfoBean.getEntAddress());
                newEntInfoBean.setTyshxydm(entInfoBean.getTyshxydm());
                newEntInfoBean.setTaskId(taskIdByqy);
                newEntInfoBean.setUsageState((short)1);
                iEntInfoService.insertSelective(newEntInfoBean);
            });
    }
    /**
     * 通过任务ID和企业集合插入数据到数据库
     *@param newqyIdList 企业ID集合
     *@param page 当前页
     *@param size 每页条数
     * @date  2019-08-15
     *  List<EntInfoBean>
     */
    @Override
    public List<EntInfoBean> selectQyEntInfoBeanByqyIdListFy(List<String> newqyIdList, int page, int size,int total) {
        PageBean pageBean = new PageBean(page,size,total);
        return entInfoBeanMapper.selectQyEntInfoBeanByqyIdLisFy(newqyIdList,pageBean);
    }

    @Override
    public int selectCountQyEntInfoBeanByqyIdListFy(List<String> newqyIdList) {
        return entInfoBeanMapper.selectCountQyEntInfoBeanByqyIdLisFy(newqyIdList);
    }
}
