package org.zhu;

import cn.hutool.core.date.StopWatch;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = Application.class)
public class TimeTest {

    /**
     * StopWatch测试时间
     */
    @Test
    public void testTime() throws InterruptedException {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start("任务1");
        Thread.sleep(1000);
        stopWatch.stop();

        // 打印任务的耗时统计
        System.out.println(stopWatch.prettyPrint());
        System.out.println(stopWatch.shortSummary());

        // 任务总览
        System.out.println("所有任务总耗时："+stopWatch.getTotalTimeMillis());
        System.out.println("任务总数："+stopWatch.getTaskCount());
    }
}
