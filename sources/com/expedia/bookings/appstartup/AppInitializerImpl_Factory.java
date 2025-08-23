package com.expedia.bookings.appstartup;

import com.expedia.bookings.androidcommon.util.Initializer;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppInitializerImpl_Factory implements InterfaceC86007c<AppInitializerImpl> {
    private final InterfaceC83974a<CoroutineContext> backgroundContextProvider;
    private final InterfaceC83974a<Set<Initializer>> backgroundInitializersProvider;

    public AppInitializerImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<Set<Initializer>> interfaceC83974a2) {
        this.backgroundContextProvider = interfaceC83974a;
        this.backgroundInitializersProvider = interfaceC83974a2;
    }

    public static AppInitializerImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<Set<Initializer>> interfaceC83974a2) {
        return new AppInitializerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AppInitializerImpl newInstance(CoroutineContext coroutineContext, InterfaceC83974a<Set<Initializer>> interfaceC83974a) {
        return new AppInitializerImpl(coroutineContext, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public AppInitializerImpl get() {
        return newInstance(this.backgroundContextProvider.get(), this.backgroundInitializersProvider);
    }
}
