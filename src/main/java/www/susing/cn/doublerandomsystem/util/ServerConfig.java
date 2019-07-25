package com.susing.hbxzjdjcgzt.util;

import org.springframework.boot.context.embedded.EmbeddedServletContainerInitializedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * describe:
 * 获取项目的ip和端口
 *
 * @author yq
 * @date 2018/12/18
 */

@Component
public class ServerConfig implements ApplicationListener<EmbeddedServletContainerInitializedEvent> {

    private static EmbeddedServletContainerInitializedEvent event;

    public static String  getUrl() {
        InetAddress address = null;
        Assert.notNull(event);
        int port = event.getEmbeddedServletContainer().getPort();
        try {
            address = InetAddress.getLocalHost();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return "http://" + address.getHostAddress()+":"+port+"/";
    }

    /**
     * Handle an application event.
     *
     * @param event the event to respond to
     */
    @Override
    public void onApplicationEvent(EmbeddedServletContainerInitializedEvent event) {
        ServerConfig.event = event;
    }
}



