package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;


import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;


@Mapper
public interface EntInfoBeanMapper {


    /**
     *
     * @mbg.generated 2019-08-05
     */
    int deleteByPrimaryKey(String entId);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int insert(EntInfoBean record);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int insertSelective(EntInfoBean record);



    /**
     *
     * @mbg.generated 2019-08-05
     */
    EntInfoBean selectByPrimaryKey(String entId);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int updateByPrimaryKeySelective(EntInfoBean record);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int updateByPrimaryKey(EntInfoBean record);
}