package www.susing.cn.doublerandomsystem.util;

import com.alibaba.fastjson.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * @author CZQ  chenzhiqiutw@qq.com
 * @file Utils.java
 * @CopyRight(C) www.jyf888.atop  ;  http://write.blog.csdn.net/postlist
 * @date 2018/12/6
 */
public class Utils {
    /**
     * 解决mybatis in语句不能大于1000的问题
     */
    private static final int IB_IN_MAX = 1000;

    /**
     * 判断字符串是否为空
     *
     * @param str
     * @return
     */
    public static boolean isEmpty(String str) {
        return str == null || "".equals(str) || "null".equals(str.toLowerCase());
    }

    /**
     * Returns true if a and b are equal, including if they are both null.
     * <p><i>Note: In platform versions 1.1 and earlier, this method only worked well if
     * both the arguments were instances of String.</i></p>
     *
     * @param a first CharSequence to check
     * @param b second CharSequence to check
     * @return true if a and b are equal
     */
    public static boolean equals(CharSequence a, CharSequence b) {
        if (a == b) {
            return true;
        }
        int length;
        if (a != null && b != null && (length = a.length()) == b.length()) {
            if (a instanceof String && b instanceof String) {
                return a.equals(b);
            } else {
                for (int i = 0; i < length; i++) {
                    if (a.charAt(i) != b.charAt(i)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /**
     * 将字符串解析为时间
     *
     * @param pattern    解析格式  如“yyyy-MM-dd”
     * @param dateString 待解析时间字符串
     * @return 返回解析时间
     * @throws ParseException
     */
    public static Date getDateByString(String pattern, String dateString) throws ParseException {
        if (isEmpty(dateString) || isEmpty(pattern)) {
            return null;
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.CHINA);
            return sdf.parse(dateString);
        }
    }

    /**
     * 将字符串解析为时间
     *
     * @param pattern 解析格式  如“yyyy-MM-dd”
     * @param date    解析时间
     * @return 返回解析时间
     * @throws ParseException
     */
    public static String getDateStringByPattern(String pattern, Date date) throws ParseException {
        if (date == null) {
            return null;
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.CHINA);
            return sdf.format(date);
        }
    }

    /**
     * 将字符串解析为时间
     *
     * @param pattern 解析格式  如“yyyy-MM-dd”
     * @param date    解析时间
     * @return 返回解析时间
     * @throws ParseException
     */
    public static String getDateStringByPattern(String pattern, Long date) throws ParseException {
        if (date == null) {
            return null;
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.CHINA);
            return sdf.format(new Date(date));
        }
    }

    /**
     * 获取当前年
     * @return String
     */
    public static String getCurrentYear(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy", Locale.CHINA);
        return sdf.format(new Date(System.currentTimeMillis()));
    }
    /**
     * 获取当前年
     * @return String
     */
    public static String getCurrentDateString(String pattern){
        if (Utils.isEmpty(pattern)){
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.CHINA);
        return sdf.format(new Date(System.currentTimeMillis()));
    }
    /**
     * 获取分页JSON数据
     *
     * @param page
     * @return
     */
    public static JSONObject getPageJson(PageBean page) {
        JSONObject pageJson = new JSONObject();
        pageJson.put("pageSize", page.getPageSize());
        pageJson.put("currentPage", page.getCurrentPage());
        pageJson.put("totalNum", page.getTotalNum());
        pageJson.put("isMore", page.getIsMore());
        pageJson.put("totalPage", page.getTotalPage());
        pageJson.put("startIndex", page.getStartIndex());
        return pageJson;
    }

    /**
     * 解决mybatis in语句不能大于1000的问题
     *
     * @param list
     * @param <T>
     * @return
     */
    public static <T> List<List<T>> getSumArrayList(List<T> list) {
        List<List<T>> objectList = new ArrayList<>();
        int iSize = list.size() / IB_IN_MAX;
        int iCount = list.size() % IB_IN_MAX;
        for (int i = 0; i <= iSize; i++) {
            List<T> newObjList = new ArrayList<>();
            if (i == iSize) {
                for (int j = i * IB_IN_MAX; j < i * IB_IN_MAX + iCount; j++) {
                    newObjList.add(list.get(j));
                }
            } else {
                for (int j = i * IB_IN_MAX; j < (i + 1) * IB_IN_MAX; j++) {
                    newObjList.add(list.get(j));
                }
            }
            if (newObjList.size() > 0) {
                objectList.add(newObjList);
            }
        }
        return objectList;
    }


}
