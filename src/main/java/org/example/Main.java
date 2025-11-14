package org.example;

import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.wss4j.dom.handler.WSHandlerConstants;
import org.example.impl.HelloServiceImpl;
import org.example.security.UTPasswordCallback;


import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello";
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress(address);

        // ✅ Define authorized users
        Map<String, String> users = new HashMap<>();
        users.put("admin", "secret");
        users.put("user", "1234");
        users.put("student", "secret123");


        // ✅ Security properties
        Map<String, Object> inProps = new HashMap<>();
        inProps.put(WSHandlerConstants.ACTION, WSHandlerConstants.USERNAME_TOKEN);
        inProps.put(WSHandlerConstants.PASSWORD_TYPE, "PasswordText");
        inProps.put(WSHandlerConstants.PW_CALLBACK_CLASS, UTPasswordCallback.class.getName());

        // ✅ Register the password handler instance (optional if you use PW_CALLBACK_CLASS)
        WSS4JInInterceptor wssIn = new WSS4JInInterceptor(inProps);

        // ✅ Add the interceptor
        factory.getInInterceptors().add(wssIn);

        // Create and start service
        factory.create();
        System.out.println("✅ Secure service running at: " + address + "?wsdl");
    }
}
