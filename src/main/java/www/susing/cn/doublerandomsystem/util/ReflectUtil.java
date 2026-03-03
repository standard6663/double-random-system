package www.susing.cn.doublerandomsystem.util;
import java.lang.reflect.Field;

public class ReflectUtil {

    /**
     * 获取obj对象fieldName的Field
     * @param obj 对象
     * @param fieldName 文件名
     * @return 返回Field
     */
    public static Field getFieldByFieldName(Object obj, String fieldName) {
        Field field = null;
        for (Class<?> clazz = obj.getClass(); clazz != Object.class; clazz = clazz.getSuperclass()) {
            try {
                field = clazz.getDeclaredField(fieldName);
                break;
            } catch (NoSuchFieldException e) {
                // 这里不用做处理，子类没有该字段可能对应的父类有，都没有就返回null。
            }
        }
        return field;
    }

    /**
     * 获取obj对象fieldName的属性值
     * @param obj 对象
     * @param fieldName 文件名
     * @return Object
     * @throws SecurityException Security异常
     * @throws IllegalArgumentException IllegalArgument异常
     * @throws IllegalAccessException IllegalAccess异常
     */
    public static Object getValueByFieldName(Object obj, String fieldName) throws SecurityException,
            IllegalArgumentException, IllegalAccessException {
        Field field = getFieldByFieldName(obj, fieldName);
        Object fieldValue = null;
        if (field != null) {
            if (field.isAccessible()) {
                fieldValue = field.get(obj);
            } else {
                field.setAccessible(true);
                fieldValue = field.get(obj);
                field.setAccessible(false);
            }
        }
        return fieldValue;
    }

    /**
     * 设置obj对象fieldName的属性值
     * @param obj 对象
     * @param fieldName 文件名
     * @param fieldValue 文件值
     * @throws SecurityException Security异常
     * @throws IllegalArgumentException IllegalArgument异常
     * @throws IllegalAccessException IllegalAccess异常
     */
    public static void setValueByFieldName(Object obj, String fieldName, Object fieldValue) throws SecurityException,
            IllegalArgumentException, IllegalAccessException {
        Field field = getFieldByFieldName(obj, fieldName);
        if (field.isAccessible()) {
            field.set(obj, fieldValue);
        } else {
            field.setAccessible(true);
            field.set(obj, fieldValue);
            field.setAccessible(false);
        }
    }
}
