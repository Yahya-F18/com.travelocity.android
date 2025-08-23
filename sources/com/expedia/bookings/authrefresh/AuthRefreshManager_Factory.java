package com.expedia.bookings.authrefresh;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AuthRefreshManager_Factory implements InterfaceC86007c<AuthRefreshManager> {
    private final InterfaceC83974a<AuthRefreshService> authRefreshServiceProvider;
    private final InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> authRefreshStatusSubjectProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;

    public AuthRefreshManager_Factory(InterfaceC83974a<AuthRefreshService> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> interfaceC83974a5) {
        this.authRefreshServiceProvider = interfaceC83974a;
        this.mainCoroutineDispatcherProvider = interfaceC83974a2;
        this.ioCoroutineDispatcherProvider = interfaceC83974a3;
        this.coroutineHelperProvider = interfaceC83974a4;
        this.authRefreshStatusSubjectProvider = interfaceC83974a5;
    }

    public static AuthRefreshManager_Factory create(InterfaceC83974a<AuthRefreshService> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> interfaceC83974a5) {
        return new AuthRefreshManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AuthRefreshManager newInstance(AuthRefreshService authRefreshService, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, CoroutineHelper coroutineHelper, AbstractC78335e<AuthRefreshStatus> abstractC78335e) {
        return new AuthRefreshManager(authRefreshService, abstractC84087k0, abstractC84087k02, coroutineHelper, abstractC78335e);
    }

    @Override // xt3.InterfaceC83974a
    public AuthRefreshManager get() {
        return newInstance(this.authRefreshServiceProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.ioCoroutineDispatcherProvider.get(), this.coroutineHelperProvider.get(), this.authRefreshStatusSubjectProvider.get());
    }
}
