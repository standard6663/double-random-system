package www.susing.cn.doublerandomsystem.util;

import javax.servlet.http.HttpServletRequest;

/**
 * 上传路径管理
 *
 * @author yq
 * <p>
 * 2017年11月11日
 */
public class UploadPathManage {

    /**
     * 通用附件上传时存放的文件路径
     * @return
     */
    public static String getFilePath() {
        String filePath="D://uploadFile/file/";
        return filePath;
    }


    /**
     * 通用附件上传时存放的数据库路径
     * @return
     */
    public static String getDbPath() {
        String filePath="upload/file/";
        return filePath;
    }


    /**
     * //富文本编辑框里面图片或其他文件上传时的存放路径
     * @param request
     * @return
     */
    public static String getUeditorFilePath(HttpServletRequest request){
        String filePath="D://uploadFile//ueditor//";
        return filePath;
    }

    /**
     * 富文本编辑框里面图片或其他文件上传时的存放数据库路径
     * @return
     */
    public static String getUeditorFileDbPath() {
        String filePath="upload/ueditor/";
        return filePath;
    }

}
