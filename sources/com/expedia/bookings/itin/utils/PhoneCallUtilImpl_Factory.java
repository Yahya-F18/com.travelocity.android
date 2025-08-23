package com.expedia.bookings.itin.utils;

import android.content.pm.PackageManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PhoneCallUtilImpl_Factory implements InterfaceC86007c<PhoneCallUtilImpl> {
    private final InterfaceC83974a<PackageManager> packageManagerProvider;

    public PhoneCallUtilImpl_Factory(InterfaceC83974a<PackageManager> interfaceC83974a) {
        this.packageManagerProvider = interfaceC83974a;
    }

    public static PhoneCallUtilImpl_Factory create(InterfaceC83974a<PackageManager> interfaceC83974a) {
        return new PhoneCallUtilImpl_Factory(interfaceC83974a);
    }

    public static PhoneCallUtilImpl newInstance(PackageManager packageManager) {
        return new PhoneCallUtilImpl(packageManager);
    }

    @Override // xt3.InterfaceC83974a
    public PhoneCallUtilImpl get() {
        return newInstance(this.packageManagerProvider.get());
    }
}
