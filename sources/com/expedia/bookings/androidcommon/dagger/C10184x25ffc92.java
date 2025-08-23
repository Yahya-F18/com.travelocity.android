package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.dagger.SharedPreferencesModule_ProvideUniqueIdentifierSharedPreferencesFactory */
/* loaded from: classes3.dex */
public final class C10184x25ffc92 implements InterfaceC86007c<SharedPreferences> {
    private final InterfaceC83974a<Context> contextProvider;

    public C10184x25ffc92(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static C10184x25ffc92 create(InterfaceC83974a<Context> interfaceC83974a) {
        return new C10184x25ffc92(interfaceC83974a);
    }

    public static SharedPreferences provideUniqueIdentifierSharedPreferences(Context context) {
        return (SharedPreferences) C86010f.m270122e(SharedPreferencesModule.INSTANCE.provideUniqueIdentifierSharedPreferences(context));
    }

    @Override // xt3.InterfaceC83974a
    public SharedPreferences get() {
        return provideUniqueIdentifierSharedPreferences(this.contextProvider.get());
    }
}
