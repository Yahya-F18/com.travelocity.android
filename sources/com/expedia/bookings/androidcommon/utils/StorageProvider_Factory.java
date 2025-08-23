package com.expedia.bookings.androidcommon.utils;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StorageProvider_Factory implements InterfaceC86007c<StorageProvider> {
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public StorageProvider_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        this.sharedPreferencesProvider = interfaceC83974a;
    }

    public static StorageProvider_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        return new StorageProvider_Factory(interfaceC83974a);
    }

    public static StorageProvider newInstance(SharedPreferences sharedPreferences) {
        return new StorageProvider(sharedPreferences);
    }

    @Override // xt3.InterfaceC83974a
    public StorageProvider get() {
        return newInstance(this.sharedPreferencesProvider.get());
    }
}
