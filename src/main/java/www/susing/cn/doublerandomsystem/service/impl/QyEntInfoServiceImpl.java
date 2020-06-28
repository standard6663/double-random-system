package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.QyEntInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;
import www.susing.cn.doublerandomsystem.util.PageBean;
import www.susing.cn.doublerandomsystem.util.PageInfo;

import javax.annotation.Resource;

import java.util.ArrayList;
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
    public List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(List<String> xzqhIdList,List<String> protypeIdList,List<String> ranTypeList,  int count) {
        List<QyEntInfoBean> entlist = new ArrayList<>();
        if(ranTypeList.size()==3 && ranTypeList.contains("01") && ranTypeList.contains("02")) {
            //查询钢筋
            int gj1 = qyEntInfoBeanMapper.selectCount("钢筋","正式");
            //查询危包
            int wb1 = qyEntInfoBeanMapper.selectCount("危险化学品包装物、容器","正式");
            //查询钢筋
            int gj2 = qyEntInfoBeanMapper.selectCount("钢筋","备选");
            //查询危包
            int wb2 = qyEntInfoBeanMapper.selectCount("危险化学品包装物、容器","备选");
            int gj = 0;
            int wb = 0;
            boolean boo = false;
            if(count==(gj1+wb1+1)){
                gj = gj1 + 1;
                wb = wb1 + 1;
                boo = true;
            }else if(count==(gj2+wb2+1)){
                gj = gj2 + 1;
                wb = wb2 + 1;
                boo = true;
            }
            //查询钢筋、危险包装物
            if(boo){
                for (String str : protypeIdList) {
                    if (str.equals("4028813c58a9bda80158aa16cb1900ab")) {//钢筋
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa16cb1900ab");
                        List<QyEntInfoBean> gjEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, gj);
                        for (QyEntInfoBean gjEnt : gjEntlist) {
                            entlist.add(gjEnt);
                        }
                    } else if (str.equals("4028813c58a9bda80158aa1d14030144")) {//危险包装
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa1d14030144");
                        List<QyEntInfoBean> wbEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, wb);
                        for (QyEntInfoBean wbEnt : wbEntlist) {
                            entlist.add(wbEnt);
                        }
                    }
                }
            }else{
                entlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList,protypeIdList,count);
            }
        }else if(ranTypeList.size()==3 && ranTypeList.contains("04") && ranTypeList.contains("05")){
            //查询电线电缆
            int dx1 = qyEntInfoBeanMapper.selectCount("电线电缆","正式");
            //查询广播电视传输设备
            int gb1 = qyEntInfoBeanMapper.selectCount("广播电视传输设备","正式");
            //查询电线电缆
            int dx2 = qyEntInfoBeanMapper.selectCount("电线电缆","备选");
            //查询广播电视传输设备
            int gb2 = qyEntInfoBeanMapper.selectCount("广播电视传输设备","备选");
            int dx = 0;
            int gb = 0;
            boolean boo = false;
            if(count==(dx1+gb1+1)){
                dx = dx1 + 1;
                gb = gb1 + 1;
                boo = true;
            }else if(count==(dx2+gb2+1)){
                dx = dx2 + 1;
                gb = gb2 + 1;
                boo = true;
            }
            //查询电线电缆、广播电视传输设备
            if(boo){
                for (String str : protypeIdList) {
                    if (str.equals("4028813c58a9bda80158aa18716300ce")) {//电线电缆
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa18716300ce");
                        List<QyEntInfoBean> dxEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, dx);
                        for (QyEntInfoBean dxEnt : dxEntlist) {
                            entlist.add(dxEnt);
                        }
                    } else if (str.equals("4028813c58a9bda80158aa1a982401aa")) {//广播电视传输设备
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa1a982401aa");
                        List<QyEntInfoBean> gbEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, gb);
                        for (QyEntInfoBean gbEnt : gbEntlist) {
                            entlist.add(gbEnt);
                        }
                    }
                }
            }else{
                entlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList,protypeIdList,count);
            }
        }else {
            entlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList,protypeIdList,count);
        }
        //已随机的不再参与随机，更改状态为3
        for (QyEntInfoBean entBean:entlist) {
            entBean.setDoubleRandomState(3);
            qyEntInfoBeanMapper.updateByPrimaryKeySelective(entBean);
        }
        return entlist;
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
