package www.susing.cn.doublerandomsystem.model.bean.hbdrs;

import lombok.Data;

import java.util.Date;

@Data
public class EntInfoBean {
    /**
     * null
     */
    private String entId;

    /**
     * 原系统ID
     */
    private String oldEntId;

    /**
     * 企业名称
     */
    private String entName;

    /**
     * 企业地址
     */
        private String entAddress;

    /**
     * 统一社会性用代码
     */
    private String tyshxydm;

    /**
     * 任务id,关联 任务信息（TASK_INFO） taskId
     */
    private String taskId;

    /**
     * 创建时间，时间格式“YYYY-MM-DD HH:mm:ss”
     */
    private Date createDate;

    /**
     * 有效状态：1.现行有效  2.删除状态
     */
    private Short usageState;
}