package com.expedia.bookings.notification;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AssetToMapUtil_Factory implements InterfaceC86007c<AssetToMapUtil> {
    private final InterfaceC83974a<Context> contextProvider;

    public AssetToMapUtil_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AssetToMapUtil_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AssetToMapUtil_Factory(interfaceC83974a);
    }

    public static AssetToMapUtil newInstance(Context context) {
        return new AssetToMapUtil(context);
    }

    @Override // xt3.InterfaceC83974a
    public AssetToMapUtil get() {
        return newInstance(this.contextProvider.get());
    }
}
