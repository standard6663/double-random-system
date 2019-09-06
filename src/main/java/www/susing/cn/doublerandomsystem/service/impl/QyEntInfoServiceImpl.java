package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.QyEntInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;
import www.susing.cn.doublerandomsystem.util.PageBean;
import www.susing.cn.doublerandomsystem.util.PageInfo;

import javax.annotation.Resource;

import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class QyEntInfoServiceImpl implements IQyEntInfoService {
    @Resource
    private QyEntInfoBeanMapper qyEntInfoBeanMapper;

    /**
     *通过行政Id查询行政Id下的所有企业
     * @param xzqhId  行政ID
     * @mbg.generated 2019-07-20
     * @return Integer
     */
    @Override
    public Integer selectCountOrderByXzqhId(String xzqhId) {
        return qyEntInfoBeanMapper.selectCountOrderByXzqhId(xzqhId);
    }
    /**
     *  通过行政区划集合和工业生产许可证分类ID
     *  注：市级查询总数包含区县的数量
     *  @param proTypeInfoBeanId 工业生产许可证分类ID
     *  @param xzquIdList 行政区划集合
     * @return Integer 查询的数量
     */
    @Override
    public Integer selectByXzqhIdListAndProTypeInfoBeanId(List<String> xzquIdList, String proTypeInfoBeanId) {
        return qyEntInfoBeanMapper.selectByXzqhIdListAndProTypeInfoBeanId(xzquIdList,proTypeInfoBeanId);
    }

    /**
     *  通过行政区划集合和工业生产许可证分类ID集合
     *  注：市级查询总数包含区县的数量
     *  @param  xzquIdList 行政区划集合
     *  @param  proTypeInfoBeanIdList 工业生产许可证分类ID
     * @return List<QyEntInfoBean>
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(List<String> xzquIdList, List<String> proTypeInfoBeanIdList) {
        return qyEntInfoBeanMapper.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzquIdList,proTypeInfoBeanIdList);
    }
    /**
     *  通过企业Id集合和和行政区划Id数量查询企业
     *  @param xzqhIdList 行政区划集合Id
     *  @param  protypeIdList 分类Id集合
     *  @param  count 数量
     * @return List<QyEntInfoBean>
     */
    @Override
    public List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(List<String> xzqhIdList,List<String> protypeIdList,  int count) {
        return qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList,protypeIdList,count);
    }

    /**
     *通过企业Id集合查询企业
     * @param qyIdList 任务ID
     * @date  2019-07-22
     * @return List<QyEntInfoBean>
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoByqyIdList(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectQyEntInfoByqyIdList(qyIdList);
    }

    /**
     *通过企业Id集合查询企业
     * @param qyIdList 任务ID
     * @param  page 当前页
     * @param  size 每页大小
     * @date  2019-07-22
     * @return  List<QyEntInfoBean>
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoByqyIdListFy(List<String> qyIdList,int page,int size,int total) {
        PageBean pageBean = new PageBean(page,size,total);
        return qyEntInfoBeanMapper.selectQyEntInfoByqyIdListFy(qyIdList,pageBean);
    }

    @Override
    public int selectCountQyEntInfoByqyIdListFy(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectCountQyEntInfoByqyIdListFy(qyIdList);
    }
}
