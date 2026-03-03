package www.susing.cn.doublerandomsystem.configuration;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import www.susing.cn.doublerandomsystem.common.DataSourceKey;

/**
 * Multiple DataSource Aspect
 *
 * @author HelloWood
 * @date 2017-08-15 11:37
 * @email hellowoodes@gmail.com
 * @Aspect:作用是把当前类标识为一个切面供容器读取
 * @Pointcut：Pointcut是植入Advice的触发条件。每个Pointcut的定义包括2部分，一是表达式，二是方法签名。方法签名必须是 public及void型。可以将Pointcut中的方法看作是一个被Advice引用的助记符，因为表达式不直观，因此我们可以通过方法签名的方式为 此表达式命名。因此Pointcut中的方法只需要方法签名，而不需要在方法体内编写实际代码。
 * @Around：环绕增强，相当于MethodInterceptor
 * @AfterReturning：后置增强，相当于AfterReturningAdvice，方法正常退出时执行
 * @Before：标识一个前置增强方法，相当于BeforeAdvice的功能，相似功能的还有
 * @AfterThrowing：异常抛出增强，相当于ThrowsAdvice
 * @After: final增强，不管是抛出异常或者正常退出都会执行
 */
@SuppressWarnings("all")
@Aspect
@Component
public class DynamicDataSourceAspect {
    private static final Logger logger = LoggerFactory.getLogger(DynamicDataSourceAspect.class);
    /**
     * 产品质监数据库
     */
    private static final String TABLE_PQC = "pqc";

    /**
     * 检验检测数据库
     */
    private static final String TABLE_JYJC= "jyjc";

    /**
     * Dao aspect.
     */
    @Pointcut("execution( * www.susing.cn.doublerandomsystem.model.mapper..*.*(..))")
    public void daoAspect() {
    }

    /**
     * Switch DataSource
     *
     * @param point the point
     */
    @Before("daoAspect()")
    public void switchDataSource(JoinPoint point) {
        //目标方法所属类的类名
        String declaringTypeName = point.getSignature().getDeclaringTypeName();
        if (declaringTypeName.contains(TABLE_PQC)) {
            DynamicDataSourceContextHolder.setDataSourceKey(DataSourceKey.slavePqc.name());
        }else if(declaringTypeName.contains(TABLE_JYJC)){
            DynamicDataSourceContextHolder.setDataSourceKey(DataSourceKey.slaveRdPush.name());
        }
    }

    /**
     * Restore DataSource
     *
     * @param point the point
     */
    @After("daoAspect())")
    public void restoreDataSource(JoinPoint point) {
        DynamicDataSourceContextHolder.clearDataSourceKey();
        logger.debug("Restore DataSource to [{}] in Method [{}]-----------------------------",
                DynamicDataSourceContextHolder.getDataSourceKey(), point.getSignature());
    }

}
