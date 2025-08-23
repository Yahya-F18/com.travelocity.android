package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SharedPreferencesModule_ProvideForceBucketPersistenceFactory implements InterfaceC86007c<PersistenceProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public SharedPreferencesModule_ProvideForceBucketPersistenceFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SharedPreferencesModule_ProvideForceBucketPersistenceFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SharedPreferencesModule_ProvideForceBucketPersistenceFactory(interfaceC83974a);
    }

    public static PersistenceProvider provideForceBucketPersistence(Context context) {
        return (PersistenceProvider) C86010f.m270122e(SharedPreferencesModule.INSTANCE.provideForceBucketPersistence(context));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return provideForceBucketPersistence(this.contextProvider.get());
    }
}
