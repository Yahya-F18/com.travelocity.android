package com.expedia.bookings.androidcommon.dagger;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.dagger.SharedPreferencesModule_ProvideUniqueIdentifierPersistenceProviderFactory */
/* loaded from: classes3.dex */
public final class C10183x15f91ad5 implements InterfaceC86007c<PersistenceProvider> {
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public C10183x15f91ad5(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        this.sharedPreferencesProvider = interfaceC83974a;
    }

    public static C10183x15f91ad5 create(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        return new C10183x15f91ad5(interfaceC83974a);
    }

    public static PersistenceProvider provideUniqueIdentifierPersistenceProvider(SharedPreferences sharedPreferences) {
        return (PersistenceProvider) C86010f.m270122e(SharedPreferencesModule.INSTANCE.provideUniqueIdentifierPersistenceProvider(sharedPreferences));
    }

    @Override // xt3.InterfaceC83974a
    public PersistenceProvider get() {
        return provideUniqueIdentifierPersistenceProvider(this.sharedPreferencesProvider.get());
    }
}
