package com.expediagroup.p150ui.platform.mojo.protocol.invoker;

import bk3.C6680b;
import com.expediagroup.p150ui.platform.mojo.protocol.api.ModuleApi;
import ij3.C34830s;
import ij3.EnumC34819h;
import ij3.EnumC34837z;
import im3.C34964a;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.io.OutputStream;
import jm3.AbstractC37318a;
import jm3.AbstractC37324g;
import jm3.C37321d;
import jm3.InterfaceC37322e;

/* loaded from: classes6.dex */
public class ApiClient {
    private static final String defaultBasePath = "http://localhost";
    private final String basePath;
    private final C37321d httpRequestFactory;
    private final C34830s objectMapper;

    public class JacksonJsonHttpContent extends AbstractC37318a {
        private final Object data;

        public JacksonJsonHttpContent(Object obj) {
            super("application/json; charset=UTF-8");
            this.data = obj;
        }

        @Override // lm3.InterfaceC44388d
        public void writeTo(OutputStream outputStream) throws IOException {
            ApiClient.this.objectMapper.m104117Q(outputStream, this.data);
        }
    }

    public ApiClient() {
        this(null, null, null, null);
    }

    private static C34830s createDefaultObjectMapper() {
        C34830s c34830sM104113M = new C34830s().m104142y(EnumC34819h.FAIL_ON_UNKNOWN_PROPERTIES).m104143z(EnumC34837z.WRITE_DATES_AS_TIMESTAMPS).m104113M(new RFC3339DateFormat());
        c34830sM104113M.m104111K(new C6680b());
        return c34830sM104113M;
    }

    public String getBasePath() {
        return this.basePath;
    }

    public C37321d getHttpRequestFactory() {
        return this.httpRequestFactory;
    }

    public C34830s getObjectMapper() {
        return this.objectMapper;
    }

    public ModuleApi moduleApi() {
        return new ModuleApi(this);
    }

    public ApiClient(String str, AbstractC37324g abstractC37324g, InterfaceC37322e interfaceC37322e, C34830s c34830s) {
        if (str == null) {
            str = defaultBasePath;
        } else if (str.endsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
            str = str.substring(0, str.length() - 1);
        }
        this.basePath = str;
        this.httpRequestFactory = (abstractC37324g == null ? C34964a.m104536a() : abstractC37324g).m111564a(interfaceC37322e);
        this.objectMapper = c34830s == null ? createDefaultObjectMapper() : c34830s;
    }
}
