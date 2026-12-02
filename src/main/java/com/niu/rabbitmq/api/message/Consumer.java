package com.niu.rabbitmq.api.message;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.util.Map;

/**
 * 消费者
 *
 * @Description: TODO
 * @Author nza
 * @Date 2020/7/3
 **/
public class Consumer {

    public static void main(String[] args) throws Exception {
        // 1.创建一个ConnectionFactory, 并进行配置
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("106.15.121.10");
        connectionFactory.setPort(5672);
        connectionFactory.setVirtualHost("/");

        // 2.通过连接工厂创建连接
        Connection conn = connectionFactory.newConnection();

        // 3.通过conn创建一个Channel
        Channel channel = conn.createChannel();

        // 4.创建一个队列
        String queueName = "test.msg";

        channel.queueDeclare(queueName, true, false, false, null);

        channel.basicConsume(queueName, true, (consumerTag, delivery) -> {
            String msg = new String(delivery.getBody());
            System.out.println("消费端: " + msg);

            // 获取头部
            Map<String, Object> headers = delivery.getProperties().getHeaders();

            System.out.println("get headers");
            System.out.println(headers.get("my1"));
            System.out.println(headers.get("my2"));
        }, consumerTag -> { });
    }
}
