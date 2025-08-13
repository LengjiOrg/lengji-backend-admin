package cn.iocoder.yudao.module.pss.constants;

/**
 * Pss Redis Key 枚举类
 *
 * @author Administrator
 */
public interface RedisKeyConstants {

    /**
     * 序号的缓存
     *
     * KEY 格式：trade_no:{prefix}
     * VALUE 数据格式：编号自增
     */
    String NO = "pss:seq_no:";

}
