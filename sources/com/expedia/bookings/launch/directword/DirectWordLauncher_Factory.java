package com.expedia.bookings.launch.directword;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DirectWordLauncher_Factory implements InterfaceC86007c<DirectWordLauncher> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public DirectWordLauncher_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.egWebViewLauncherProvider = interfaceC83974a2;
        this.deviceUserAgentIdProvider = interfaceC83974a3;
    }

    public static DirectWordLauncher_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3) {
        return new DirectWordLauncher_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DirectWordLauncher newInstance(PointOfSaleSource pointOfSaleSource, EGWebViewLauncher eGWebViewLauncher, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new DirectWordLauncher(pointOfSaleSource, eGWebViewLauncher, deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DirectWordLauncher get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.egWebViewLauncherProvider.get(), this.deviceUserAgentIdProvider.get());
    }
}
