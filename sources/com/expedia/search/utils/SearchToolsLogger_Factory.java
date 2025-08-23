package com.expedia.search.utils;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchToolsLogger_Factory implements InterfaceC86007c<SearchToolsLogger> {
    private final InterfaceC83974a<RemoteLogger> loggerProvider;

    public SearchToolsLogger_Factory(InterfaceC83974a<RemoteLogger> interfaceC83974a) {
        this.loggerProvider = interfaceC83974a;
    }

    public static SearchToolsLogger_Factory create(InterfaceC83974a<RemoteLogger> interfaceC83974a) {
        return new SearchToolsLogger_Factory(interfaceC83974a);
    }

    public static SearchToolsLogger newInstance(RemoteLogger remoteLogger) {
        return new SearchToolsLogger(remoteLogger);
    }

    @Override // xt3.InterfaceC83974a
    public SearchToolsLogger get() {
        return newInstance(this.loggerProvider.get());
    }
}
