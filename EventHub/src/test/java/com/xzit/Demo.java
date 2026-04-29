package com.xzit;

import com.aliyun.oss.*;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;

import java.io.FileInputStream;

public class Demo {

    public static void main(String[] args) throws Exception {
        String endpoint = "https://oss-cn-hangzhou.aliyuncs.com";
        String bucketName = "event-hub";
        String objectName = "001.jpg";

        // 从环境变量读取
        String ACCESS_KEY_ID = System.getenv("OSS_ACCESS_KEY_ID");
        String ACCESS_KEY_SECRET = System.getenv("OSS_ACCESS_KEY_SECRET");

        if (ACCESS_KEY_ID == null || ACCESS_KEY_SECRET == null) {
            throw new RuntimeException("OSS_ACCESS_KEY_ID 或 OSS_ACCESS_KEY_SECRET 未设置");
        }

        OSS ossClient = new OSSClientBuilder().build(endpoint, ACCESS_KEY_ID, ACCESS_KEY_SECRET);

        try {
            PutObjectRequest putObjectRequest = new PutObjectRequest(
                    bucketName,
                    objectName,
                    new FileInputStream("C:\\Users\\17957\\OneDrive\\图片\\联想截图\\a1b7b0ae58d6d5d1f8e4bd772262829c.jpg")
            );

            PutObjectResult result = ossClient.putObject(putObjectRequest);
            System.out.println("上传成功");
        } catch (OSSException oe) {
            System.out.println("Caught an OSSException, which means your request made it to OSS, "
                    + "but was rejected with an error response for some reason.");
            System.out.println("Error Message:" + oe.getErrorMessage());
            System.out.println("Error Code:" + oe.getErrorCode());
            System.out.println("Request ID:" + oe.getRequestId());
            System.out.println("Host ID:" + oe.getHostId());
        } catch (ClientException ce) {
            System.out.println("Caught an ClientException, which means the client encountered "
                    + "a serious internal problem while trying to communicate with OSS, "
                    + "such as not being able to access the network.");
            System.out.println("Error Message:" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }
}
