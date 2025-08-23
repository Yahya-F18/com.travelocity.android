package org.apache.http;

import bx3.InterfaceC7200a;
import zw3.C88836f;
import zw3.InterfaceC88831a;
import zw3.InterfaceC88832b;

/* loaded from: classes11.dex */
public interface HttpMessage {
    void addHeader(String str, String str2);

    void addHeader(InterfaceC88831a interfaceC88831a);

    boolean containsHeader(String str);

    InterfaceC88831a[] getAllHeaders();

    InterfaceC88831a getFirstHeader(String str);

    InterfaceC88831a[] getHeaders(String str);

    InterfaceC88831a getLastHeader(String str);

    @Deprecated
    InterfaceC7200a getParams();

    C88836f getProtocolVersion();

    InterfaceC88832b headerIterator();

    InterfaceC88832b headerIterator(String str);

    void removeHeader(InterfaceC88831a interfaceC88831a);

    void removeHeaders(String str);

    void setHeader(String str, String str2);

    void setHeader(InterfaceC88831a interfaceC88831a);

    void setHeaders(InterfaceC88831a[] interfaceC88831aArr);

    @Deprecated
    void setParams(InterfaceC7200a interfaceC7200a);
}
