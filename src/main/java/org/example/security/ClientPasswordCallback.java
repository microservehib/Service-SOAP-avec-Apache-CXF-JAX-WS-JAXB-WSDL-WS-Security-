package org.example.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.*;
import java.io.IOException;

public class ClientPasswordCallback implements CallbackHandler {
    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback cb : callbacks) {
            if (cb instanceof WSPasswordCallback pc) {
                if ("student".equals(pc.getIdentifier())) {   // ✅ same as username
                    pc.setPassword("secret123");             // ✅ same as server's expected password
                }
            }
        }
    }
}
