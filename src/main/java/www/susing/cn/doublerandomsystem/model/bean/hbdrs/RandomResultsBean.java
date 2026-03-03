package www.susing.cn.doublerandomsystem.model.bean.hbdrs;

import java.util.Date;

public class RandomResultsBean {
    private String randomResultId;

    private String taskId;

    private String relateId;

    private Short type;

    private Date createDate;

    private Short usageState;

    /**
     * 临时存放产品名称-随机任务
     */
    private String proType;

    public String getRandomResultId() {
        return randomResultId;
    }

    public void setRandomResultId(String randomResultId) {
        this.randomResultId = randomResultId;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getRelateId() {
        return relateId;
    }

    public void setRelateId(String relateId) {
        this.relateId = relateId;
    }

    public Short getType() {
        return type;
    }

    public void setType(Short type) {
        this.type = type;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Short getUsageState() {
        return usageState;
    }

    public void setUsageState(Short usageState) {
        this.usageState = usageState;
    }

    public String getProType() {
        return proType;
    }

    public void setProType(String proType) {
        this.proType = proType;
    }
}