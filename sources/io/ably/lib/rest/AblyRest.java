package io.ably.lib.rest;

import io.ably.lib.types.AblyException;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.util.JavaPlatformAgentProvider;

/* loaded from: classes11.dex */
public class AblyRest extends AblyBase {
    public AblyRest(String str) throws AblyException {
        super(str, new JavaPlatformAgentProvider());
    }

    public AblyRest(ClientOptions clientOptions) throws AblyException {
        super(clientOptions, new JavaPlatformAgentProvider());
    }
}
