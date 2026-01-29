package cn.gbase;

import java.io.IOException;
import java.io.InputStream;
import java.lang.management.ManagementFactory;

public class PJX {

    public static void main(String[] args) throws IOException {
        // 获取当前进程的 PID
        String pid = ManagementFactory.getRuntimeMXBean().getName();
        // 处理格式 "pid@hostname"（如 "12345@myhost"）
        String processId = pid.split("@")[0];
        System.out.println("Current PID: " + processId);


        Process process = Runtime.getRuntime().exec("pstack " + processId);

        InputStream inputStream = process.getInputStream();
        InputStream errorStream = process.getErrorStream();


    }
}
