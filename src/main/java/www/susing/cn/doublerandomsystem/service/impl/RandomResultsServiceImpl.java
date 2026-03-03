package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.RandomResultsBeanMapper;
import www.susing.cn.doublerandomsystem.service.IRandomResultsService;
import www.susing.cn.doublerandomsystem.util.DateUtil;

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
public class RandomResultsServiceImpl implements IRandomResultsService {
    @Resource
    private RandomResultsBeanMapper randomResultsBeanMapper;




    /**
     *通过分类Id和企业证书类型ID集合查询专家
     * @param taskId 任务ID
     * @param qyEntInfoBeanSjList 企业集合
     * @date  2019-07-22
     */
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
            randomResultsBean.setProType(qyEntInfoBean.getProType());
            randomResultsBeanMapper.insertSelective(randomResultsBean);

        });

    }
    /**
     *插入数据到数据库
     * @param taskId 任务ID
     * @param orgZjSjUserBeanList 专家集合
     * @date  2019-07-22
     */

    @Override
    public void insertOrgZjUserBean(List<OrgZjUserBean> orgZjSjUserBeanList, String taskId) {
        orgZjSjUserBeanList.forEach(qyEntInfoBean -> {
            RandomResultsBean randomResultsBean=new RandomResultsBean();
            randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
            randomResultsBean.setTaskId(taskId);
            randomResultsBean.setCreateDate(new Date());
            randomResultsBean.setType((short)2);
            randomResultsBean.setRelateId(qyEntInfoBean.getId());
            randomResultsBean.setUsageState((short)1);
            randomResultsBeanMapper.insertSelective(randomResultsBean);
        });

    }
    /**
     *通过任务Id查询结果数据
     * @param taskId 任务ID
     * @date  2019-07-22
     * @return List<RandomResultsBean>
     */

    @Override
    public List<RandomResultsBean> selectByTaskId(String taskId) {
        return randomResultsBeanMapper.selectByTaskId(taskId);
    }
    /**
     *检验检测机构随机结果插入数据到数据库
     * @param taskId 任务ID
     * @param jgLaboraInfoBeanList 检验检测机构随机结果
     * @date  2019-07-22
     *
     */
    @Override
    public void insertjgLaboraInfoBeanList(List<JgLaboraInfoBean> jgLaboraInfoBeanList, String taskId) {
            jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
                RandomResultsBean randomResultsBean=new RandomResultsBean();
                randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
                randomResultsBean.setTaskId(taskId);
                randomResultsBean.setCreateDate(new Date());
                randomResultsBean.setType((short)3);
                randomResultsBean.setRelateId(jgLaboraInfoBean.getLiid());
                randomResultsBean.setUsageState((short)1);
                randomResultsBeanMapper.insertSelective(randomResultsBean);

            });
    }

    /**
     *专家随机结果插入数据到数据库
     * @param taskId 任务ID
     * @param orgZjUserJyjcBeanList 专家集合
     * @date  2019-07-22
     */
    @Override
    public void insertorgZjUserJyjcBeanList(List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList, String taskId) {
        orgZjUserJyjcBeanList.forEach(orgZjUserJyjcBean -> {
            RandomResultsBean randomResultsBean=new RandomResultsBean();
            randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
            randomResultsBean.setTaskId(taskId);
            randomResultsBean.setCreateDate(new Date());
            randomResultsBean.setType((short)4);
            randomResultsBean.setRelateId(orgZjUserJyjcBean.getId());
            randomResultsBean.setUsageState((short)1);
            randomResultsBeanMapper.insertSelective(randomResultsBean);
        });
    }
    /**
     *专家随机结果插入数据到数据库
     * @param taskInfoIdList 任务ID集合
     *  @date 2019-07-22
     * @return  List<RandomResultsBean>
     */
    @Override
    public List<RandomResultsBean> selectRandomResultsBytaskInfoIdList(List<String> taskInfoIdList) {
        return randomResultsBeanMapper.selectRandomResultsBytaskInfoIdList(taskInfoIdList);
    }

    /**
     *企业随机结果插入数据到数据库
     * @param entInfoBeanList 任务ID集合
     * @param taskId 任务id
     *  @date 2019-08-06
     */
    @Override
    public void insertEntInfoBean(List<EntInfoBean> entInfoBeanList,String taskId) {
        entInfoBeanList.forEach(entInfoBean -> {
            RandomResultsBean randomResultsBean=new RandomResultsBean();
            randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
            randomResultsBean.setTaskId(taskId);
            randomResultsBean.setCreateDate(new Date());
            randomResultsBean.setType((short)5);
            randomResultsBean.setRelateId(entInfoBean.getEntId());
            randomResultsBean.setUsageState((short)1);
            randomResultsBeanMapper.insertSelective(randomResultsBean);
        });
    }
    /**
     *企业随机结果插入数据到数据库
     * @param expertInfoBeanList 企业集合
     * @param taskId 任务ID
     *  @date 2019-08-06
     */
    @Override
    public void insertExpertInfoBean(List<ExpertInfoBean> expertInfoBeanList, String taskId) {
        expertInfoBeanList.forEach(expertInfoBean -> {
            RandomResultsBean randomResultsBean=new RandomResultsBean();
            randomResultsBean.setRandomResultId(UUID.randomUUID().toString());
            randomResultsBean.setTaskId(taskId);
            randomResultsBean.setCreateDate(new Date());
            randomResultsBean.setType((short)6);
            randomResultsBean.setRelateId(expertInfoBean.getExpertId());
            randomResultsBean.setUsageState((short)1);
            randomResultsBeanMapper.insertSelective(randomResultsBean);
        });
    }

    @Override
    public List<RandomResultsBean> getEntResult(String taskId,String entId) {
        return randomResultsBeanMapper.getEntResult(taskId,entId);
    }


}
