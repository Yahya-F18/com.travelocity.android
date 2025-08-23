package com.expedia.bookings.androidcommon.permissions;

import android.content.Context;
import androidx.core.app.C3747q;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PermissionsCheckProvider_Factory implements InterfaceC86007c<PermissionsCheckProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<C3747q> notificationManagerCompatProvider;
    private final InterfaceC83974a<ObserveAppState> observeAppStateProvider;

    public PermissionsCheckProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ObserveAppState> interfaceC83974a2, InterfaceC83974a<C3747q> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.observeAppStateProvider = interfaceC83974a2;
        this.notificationManagerCompatProvider = interfaceC83974a3;
    }

    public static PermissionsCheckProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ObserveAppState> interfaceC83974a2, InterfaceC83974a<C3747q> interfaceC83974a3) {
        return new PermissionsCheckProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PermissionsCheckProvider newInstance(Context context, ObserveAppState observeAppState, C3747q c3747q) {
        return new PermissionsCheckProvider(context, observeAppState, c3747q);
    }

    @Override // xt3.InterfaceC83974a
    public PermissionsCheckProvider get() {
        return newInstance(this.contextProvider.get(), this.observeAppStateProvider.get(), this.notificationManagerCompatProvider.get());
    }
}
