package com.expedia.bookings.template;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TemplateContextProviderImpl_Factory implements InterfaceC86007c<TemplateContextProviderImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DeviceTypeSource> deviceTypeProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TemplateContextProviderImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3, InterfaceC83974a<BuildConfigProvider> interfaceC83974a4, InterfaceC83974a<DeviceTypeSource> interfaceC83974a5) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.deviceUserAgentIdProvider = interfaceC83974a2;
        this.userStateProvider = interfaceC83974a3;
        this.buildConfigProvider = interfaceC83974a4;
        this.deviceTypeProvider = interfaceC83974a5;
    }

    public static TemplateContextProviderImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3, InterfaceC83974a<BuildConfigProvider> interfaceC83974a4, InterfaceC83974a<DeviceTypeSource> interfaceC83974a5) {
        return new TemplateContextProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TemplateContextProviderImpl newInstance(PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, UserState userState, BuildConfigProvider buildConfigProvider, DeviceTypeSource deviceTypeSource) {
        return new TemplateContextProviderImpl(pointOfSaleSource, deviceUserAgentIdProvider, userState, buildConfigProvider, deviceTypeSource);
    }

    @Override // xt3.InterfaceC83974a
    public TemplateContextProviderImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.deviceUserAgentIdProvider.get(), this.userStateProvider.get(), this.buildConfigProvider.get(), this.deviceTypeProvider.get());
    }
}
