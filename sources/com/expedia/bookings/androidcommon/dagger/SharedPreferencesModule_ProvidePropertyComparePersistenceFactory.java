package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SharedPreferencesModule_ProvidePropertyComparePersistenceFactory implements InterfaceC86007c<PersistenceProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public SharedPreferencesModule_ProvidePropertyComparePersistenceFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SharedPreferencesModule_ProvidePropertyComparePersistenceFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SharedPreferencesModule_ProvidePropertyComparePersistenceFactory(interfaceC83974a);
    }

    public static PersistenceProvider providePropertyComparePersistence(Context context) {
        return (PersistenceProvider) C86010f.m270122e(SharedPreferencesModule.INSTANCE.providePropertyComparePersistence(context));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return providePropertyComparePersistence(this.contextProvider.get());
    }
}
