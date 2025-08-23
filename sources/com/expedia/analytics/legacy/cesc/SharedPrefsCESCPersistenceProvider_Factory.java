package com.expedia.analytics.legacy.cesc;

import android.content.Context;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SharedPrefsCESCPersistenceProvider_Factory implements InterfaceC86007c<SharedPrefsCESCPersistenceProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;

    public SharedPrefsCESCPersistenceProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
    }

    public static SharedPrefsCESCPersistenceProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        return new SharedPrefsCESCPersistenceProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SharedPrefsCESCPersistenceProvider newInstance(Context context, C19427e c19427e) {
        return new SharedPrefsCESCPersistenceProvider(context, c19427e);
    }

    @Override // xt3.InterfaceC83974a
    public SharedPrefsCESCPersistenceProvider get() {
        return newInstance(this.contextProvider.get(), this.gsonProvider.get());
    }
}
