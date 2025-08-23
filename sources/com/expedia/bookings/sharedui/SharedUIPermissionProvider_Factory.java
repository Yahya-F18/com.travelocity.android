package com.expedia.bookings.sharedui;

import sz2.InterfaceC71247a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUIPermissionProvider_Factory implements InterfaceC86007c<SharedUIPermissionProvider> {
    private final InterfaceC83974a<InterfaceC71247a> notificationPermissionRequesterProvider;

    public SharedUIPermissionProvider_Factory(InterfaceC83974a<InterfaceC71247a> interfaceC83974a) {
        this.notificationPermissionRequesterProvider = interfaceC83974a;
    }

    public static SharedUIPermissionProvider_Factory create(InterfaceC83974a<InterfaceC71247a> interfaceC83974a) {
        return new SharedUIPermissionProvider_Factory(interfaceC83974a);
    }

    public static SharedUIPermissionProvider newInstance(InterfaceC71247a interfaceC71247a) {
        return new SharedUIPermissionProvider(interfaceC71247a);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIPermissionProvider get() {
        return newInstance(this.notificationPermissionRequesterProvider.get());
    }
}
