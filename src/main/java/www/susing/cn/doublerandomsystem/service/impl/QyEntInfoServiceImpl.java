package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.pqc.ProTypeInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.ProTypeInfoBeanMapper;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.QyEntInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;
import www.susing.cn.doublerandomsystem.util.PageBean;
import www.susing.cn.doublerandomsystem.util.PageInfo;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
    @Resource
    private ProTypeInfoBeanMapper proTypeInfoBeanMapper;

    /**
     * 通过行政Id查询行政Id下的所有企业
     *
     * @param xzqhId 行政ID
     * @return Integer
     * @mbg.generated 2019-07-20
     */
    @Override
    public Integer selectCountOrderByXzqhId(String xzqhId) {
        return qyEntInfoBeanMapper.selectCountOrderByXzqhId(xzqhId);
    }

    /**
     * 通过行政区划集合和工业生产许可证分类ID
     * 注：市级查询总数包含区县的数量
     *
     * @param proTypeInfoBeanId 工业生产许可证分类ID
     * @param xzquIdList        行政区划集合
     * @return Integer 查询的数量
     */
    @Override
    public Integer selectByXzqhIdListAndProTypeInfoBeanId(List<String> xzquIdList, String proTypeInfoBeanId) {
        return qyEntInfoBeanMapper.selectByXzqhIdListAndProTypeInfoBeanId(xzquIdList, proTypeInfoBeanId);
    }

    /**
     * 通过行政区划集合和工业生产许可证分类ID集合
     * 注：市级查询总数包含区县的数量
     *
     * @param xzquIdList            行政区划集合
     * @param proTypeInfoBeanIdList 工业生产许可证分类ID
     * @return List<QyEntInfoBean>
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(List<String> xzquIdList, List<String> proTypeInfoBeanIdList) {
        return qyEntInfoBeanMapper.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzquIdList, proTypeInfoBeanIdList);
    }

    /**
     * 通过企业Id集合和和行政区划Id数量查询企业
     *
     * @param xzqhIdList    行政区划集合Id
     * @param protypeIdList 分类Id集合
     * @param count         数量
     * @param count3        备选数量
     * @return List<QyEntInfoBean>
     */
    @Override
    public List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(List<String> xzqhIdList, List<String> protypeIdList, List<String> ranTypeList, int count, int count3) {
        StringBuffer protype = new StringBuffer();
        for (String s : protypeIdList) {
            ProTypeInfoBean proTypeInfoBean = proTypeInfoBeanMapper.selectByPrimaryKey(s);
            protype.append(proTypeInfoBean.getProTypecategory());
            protype.append("、");
        }
        String proname = protype.substring(0, protype.length() - 1);
        List<String> entIdlist = new ArrayList<>();
        if (ranTypeList.size() == 3 && ranTypeList.contains("01") && ranTypeList.contains("02")) {
            //查询钢筋
            int gj1 = qyEntInfoBeanMapper.selectCount("建筑用钢筋", "正式");
            //查询危包
            int wb1 = qyEntInfoBeanMapper.selectCount("危险化学品包装物及容器", "正式");
            //查询钢筋
            int gj2 = qyEntInfoBeanMapper.selectCount("建筑用钢筋", "备选");
            //查询危包
            int wb2 = qyEntInfoBeanMapper.selectCount("危险化学品包装物及容器", "备选");
            int gj = 0;
            int wb = 0;
            boolean boo = false;
            if (count == (gj1 + wb1 + 1) && count3 == (gj2 + wb2 + 1)) {
                gj = gj1 + gj2 + 1;
                wb = wb1 + wb2 + 1;
                boo = true;
            }
            //查询钢筋、危险包装物
            if (boo) {
                for (String str : protypeIdList) {
                    if (str.equals("4028813c58a9bda80158aa16cb1900ab")) {//建筑用钢筋
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa16cb1900ab");
                        List<QyEntInfoBean> gjEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, gj);
                        for (int i = 0; i < gjEntlist.size(); i++) {
                            gjEntlist.get(i).setTypeinfoId("建筑用钢筋");
                            if (i + 1 > gj1) {
                                gjEntlist.get(i).setDoubleRandomState(4);
                            } else {
                                gjEntlist.get(i).setDoubleRandomState(3);
                            }
                            qyEntInfoBeanMapper.updateByPrimaryKeySelective(gjEntlist.get(i));
                            entIdlist.add(gjEntlist.get(i).getId());
                        }
                    } else if (str.equals("4028813c58a9bda80158aa1d14030144")) {//危险包装
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa1d14030144");
                        List<QyEntInfoBean> wbEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, wb);
                        for (int j = 0; j < wbEntlist.size(); j++) {
                            wbEntlist.get(j).setTypeinfoId("危险化学品包装物及容器");
                            if (j + 1 > wb1) {
                                wbEntlist.get(j).setDoubleRandomState(4);
                            } else {
                                wbEntlist.get(j).setDoubleRandomState(3);
                            }
                            qyEntInfoBeanMapper.updateByPrimaryKeySelective(wbEntlist.get(j));
                            entIdlist.add(wbEntlist.get(j).getId());
                        }
                    }
                }
            } else {
                List<QyEntInfoBean> list = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, protypeIdList, count + count3 - 1);
                for (int k = 0; k < list.size(); k++) {
                    list.get(k).setTypeinfoId(proname);
                    if (k + 2 > count) {
                        list.get(k).setDoubleRandomState(4);
                    } else {
                        list.get(k).setDoubleRandomState(3);
                    }
                    qyEntInfoBeanMapper.updateByPrimaryKeySelective(list.get(k));
                    entIdlist.add(list.get(k).getId());
                }
            }
        } else if (ranTypeList.size() == 3 && ranTypeList.contains("04") && ranTypeList.contains("05")) {
            //查询电线电缆
            int dx1 = qyEntInfoBeanMapper.selectCount("电线电缆", "正式");
            //查询广播电视传输设备
            int gb1 = qyEntInfoBeanMapper.selectCount("广播电视传输设备", "正式");
            //查询电线电缆
            int dx2 = qyEntInfoBeanMapper.selectCount("电线电缆", "备选");
            //查询广播电视传输设备
            int gb2 = qyEntInfoBeanMapper.selectCount("广播电视传输设备", "备选");
            int dx = 0;
            int gb = 0;
            boolean boo = false;
            if (count == (dx1 + gb1 + 1) && count3 == (dx2 + gb2 + 1)) {
                dx = dx1 + dx2 + 1;
                gb = gb1 + gb2 + 1;
                boo = true;
            }
            //查询电线电缆、广播电视传输设备
            if (boo) {
                for (String str : protypeIdList) {
                    if (str.equals("4028813c58a9bda80158aa18716300ce")) {//电线电缆
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa18716300ce");
                        List<QyEntInfoBean> dxEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, dx);
                        for (int i = 0; i < dxEntlist.size(); i++) {
                            dxEntlist.get(i).setTypeinfoId("电线电缆");
                            if (i + 1 > dx1) {
                                dxEntlist.get(i).setDoubleRandomState(4);
                            } else {
                                dxEntlist.get(i).setDoubleRandomState(3);
                            }
                            qyEntInfoBeanMapper.updateByPrimaryKeySelective(dxEntlist.get(i));
                            entIdlist.add(dxEntlist.get(i).getId());
                        }
                    } else if (str.equals("4028813c58a9bda80158aa1a982401aa")) {//广播电视传输设备
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa1a982401aa");
                        List<QyEntInfoBean> gbEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, gb);
                        for (int j = 0; j < gbEntlist.size(); j++) {
                            gbEntlist.get(j).setTypeinfoId("广播电视传输设备");
                            if (j + 1 > gb1) {
                                gbEntlist.get(j).setDoubleRandomState(4);
                            } else {
                                gbEntlist.get(j).setDoubleRandomState(3);
                            }
                            qyEntInfoBeanMapper.updateByPrimaryKeySelective(gbEntlist.get(j));
                            entIdlist.add(gbEntlist.get(j).getId());
                        }
                    }
                }
            } else {
                List<QyEntInfoBean> list = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, protypeIdList, count + count3 - 1);
                for (int k = 0; k < list.size(); k++) {
                    list.get(k).setTypeinfoId(proname);
                    if (k + 2 > count) {
                        list.get(k).setDoubleRandomState(4);
                    } else {
                        list.get(k).setDoubleRandomState(3);
                    }
                    qyEntInfoBeanMapper.updateByPrimaryKeySelective(list.get(k));
                    entIdlist.add(list.get(k).getId());
                }
            }
        } else if (ranTypeList.size() == 3 && ranTypeList.contains("01") && ranTypeList.contains("03")) {
            //查询建筑用钢筋
            int dx1 = qyEntInfoBeanMapper.selectCount("建筑用钢筋", "正式");
            //查询水泥
            int gb1 = qyEntInfoBeanMapper.selectCount("水泥", "正式");
            //查询建筑用钢筋
            int dx2 = qyEntInfoBeanMapper.selectCount("建筑用钢筋", "备选");
            //查询水泥
            int gb2 = qyEntInfoBeanMapper.selectCount("水泥", "备选");
            int dx = 0;
            int gb = 0;
            boolean boo = false;
            if (count == (dx1 + gb1 + 1) && count3 == (dx2 + gb2 + 1)) {
                dx = dx1 + dx2 + 1;
                gb = gb1 + gb2 + 1;
                boo = true;
            }
            //查询电线电缆、广播电视传输设备
            if (boo) {
                for (String str : protypeIdList) {
                    if (str.equals("4028813c58a9bda80158aa16cb1900ab")) {//建筑用钢筋
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa16cb1900ab");
                        List<QyEntInfoBean> dxEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, dx);
                        for (int i = 0; i < dxEntlist.size(); i++) {
                            dxEntlist.get(i).setTypeinfoId("建筑用钢筋");
                            if (i + 1 > dx1) {
                                dxEntlist.get(i).setDoubleRandomState(4);
                            } else {
                                dxEntlist.get(i).setDoubleRandomState(3);
                            }
                            qyEntInfoBeanMapper.updateByPrimaryKeySelective(dxEntlist.get(i));
                            entIdlist.add(dxEntlist.get(i).getId());
                        }
                    } else if (str.equals("4028813c58a9bda80158aa1c64e90138")) {//水泥
                        List<String> newProtypeIdList = new ArrayList<>();
                        newProtypeIdList.add("4028813c58a9bda80158aa1c64e90138");
                        List<QyEntInfoBean> gbEntlist = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, newProtypeIdList, gb);
                        for (int j = 0; j < gbEntlist.size(); j++) {
                            gbEntlist.get(j).setTypeinfoId("水泥");
                            if (j + 1 > gb1) {
                                gbEntlist.get(j).setDoubleRandomState(4);
                            } else {
                                gbEntlist.get(j).setDoubleRandomState(3);
                            }
                            qyEntInfoBeanMapper.updateByPrimaryKeySelective(gbEntlist.get(j));
                            entIdlist.add(gbEntlist.get(j).getId());
                        }
                    }
                }
            } else {
                List<QyEntInfoBean> list = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, protypeIdList, count + count3 - 1);
                for (int k = 0; k < list.size(); k++) {
                    list.get(k).setTypeinfoId(proname);
                    if (k + 2 > count) {
                        list.get(k).setDoubleRandomState(4);
                    } else {
                        list.get(k).setDoubleRandomState(3);
                    }
                    qyEntInfoBeanMapper.updateByPrimaryKeySelective(list.get(k));
                    entIdlist.add(list.get(k).getId());
                }
            }
        } else {
            List<QyEntInfoBean> list = qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(xzqhIdList, protypeIdList, count + count3 - 1);
            for (int k = 0; k < list.size(); k++) {
                list.get(k).setTypeinfoId(proname);
                if (k + 2 > count) {
                    list.get(k).setDoubleRandomState(4);
                } else {
                    list.get(k).setDoubleRandomState(3);
                }
                qyEntInfoBeanMapper.updateByPrimaryKeySelective(list.get(k));
                entIdlist.add(list.get(k).getId());
            }
        }

        return qyEntInfoBeanMapper.selectQyEntInfoByqyIdListOrder(entIdlist);
    }

    /**
     * 通过企业Id集合查询企业
     *
     * @param qyIdList 任务ID
     * @return List<QyEntInfoBean>
     * @date 2019-07-22
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoByqyIdList(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectQyEntInfoByqyIdList(qyIdList);
    }

    @Override
    public List<Map<String, Object>> selectQyZsInfoByqyIdList(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectQyZsInfoByqyIdList(qyIdList);
    }

    @Override
    public List<Map<String, Object>> selectQySpzsInfoByqyIdList(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectQySpzsInfoByqyIdList(qyIdList);
    }

    @Override
    public List<QyEntInfoBean> selectQyEntInfoByqyIdListOrder(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectQyEntInfoByqyIdListOrder(qyIdList);
    }

    /**
     * 通过企业Id集合查询企业
     *
     * @param qyIdList 任务ID
     * @param page     当前页
     * @param size     每页大小
     * @return List<QyEntInfoBean>
     * @date 2019-07-22
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoByqyIdListFy(List<String> qyIdList, int page, int size, int total) {
        PageBean pageBean = new PageBean(page, size, total);
        return qyEntInfoBeanMapper.selectQyEntInfoByqyIdListFy(qyIdList, pageBean);
    }

    @Override
    public int selectCountQyEntInfoByqyIdListFy(List<String> qyIdList) {
        return qyEntInfoBeanMapper.selectCountQyEntInfoByqyIdListFy(qyIdList);
    }

    @Override
    public List<QyEntInfoBean> selectQyEntInfoListByXzqh(String xzqhCode, int randomNumber) {
        return qyEntInfoBeanMapper.selectQyEntInfoListByXzqh(xzqhCode, randomNumber);
    }
}
