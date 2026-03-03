package www.susing.cn.doublerandomsystem.model.bean.hbdrs;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class TaskInfoBean {
    private String taskId;

    private String taskName;

    private Short taskType;

    private Date createDate;

    private Short usageState;

    private String ipAddress;

    private Short publicType;

    private String foodPack;

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Short getTaskType() {
        return taskType;
    }

    public void setTaskType(Short taskType) {
        this.taskType = taskType;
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

    public String getIpAddress() { return ipAddress; }

    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public Short getPublicType() {
        return publicType;
    }

    public void setPublicType(Short publicType) {
        this.publicType = publicType;
    }

    public String getFoodPack() { return foodPack; }

    public void setFoodPack(String foodPack) { this.foodPack = foodPack; }
}