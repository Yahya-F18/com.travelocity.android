package com.expedia.bookings.androidcommon.trustwidget;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TrustWidgetPayloadProviderImpl_Factory implements InterfaceC86007c<TrustWidgetPayloadProviderImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public TrustWidgetPayloadProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static TrustWidgetPayloadProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new TrustWidgetPayloadProviderImpl_Factory(interfaceC83974a);
    }

    public static TrustWidgetPayloadProviderImpl newInstance(Context context) {
        return new TrustWidgetPayloadProviderImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public TrustWidgetPayloadProviderImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
