package com.expedia.bookings.androidcommon.stories;

import androidx.media3.datasource.InterfaceC4223a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StoriesCacheImpl_Factory implements InterfaceC86007c<StoriesCacheImpl> {
    private final InterfaceC83974a<InterfaceC4223a.a> cacheDataSourceFactoryProvider;

    public StoriesCacheImpl_Factory(InterfaceC83974a<InterfaceC4223a.a> interfaceC83974a) {
        this.cacheDataSourceFactoryProvider = interfaceC83974a;
    }

    public static StoriesCacheImpl_Factory create(InterfaceC83974a<InterfaceC4223a.a> interfaceC83974a) {
        return new StoriesCacheImpl_Factory(interfaceC83974a);
    }

    public static StoriesCacheImpl newInstance(InterfaceC4223a.a aVar) {
        return new StoriesCacheImpl(aVar);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesCacheImpl get() {
        return newInstance(this.cacheDataSourceFactoryProvider.get());
    }
}
