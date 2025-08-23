package com.expedia.bookings.androidcommon.sponsoredcontent;

import android.content.Context;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MesoEventCollectorDataSourceImpl_Factory implements InterfaceC86007c<MesoEventCollectorDataSourceImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<MesoEventApi> mesoEventApiProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;

    public MesoEventCollectorDataSourceImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<MesoEventApi> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        this.contextProvider = interfaceC83974a;
        this.remoteLoggerProvider = interfaceC83974a2;
        this.buildConfigProvider = interfaceC83974a3;
        this.mesoEventApiProvider = interfaceC83974a4;
        this.dispatcherProvider = interfaceC83974a5;
    }

    public static MesoEventCollectorDataSourceImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<MesoEventApi> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        return new MesoEventCollectorDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static MesoEventCollectorDataSourceImpl newInstance(Context context, RemoteLogger remoteLogger, BuildConfigProvider buildConfigProvider, MesoEventApi mesoEventApi, AbstractC84087k0 abstractC84087k0) {
        return new MesoEventCollectorDataSourceImpl(context, remoteLogger, buildConfigProvider, mesoEventApi, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public MesoEventCollectorDataSourceImpl get() {
        return newInstance(this.contextProvider.get(), this.remoteLoggerProvider.get(), this.buildConfigProvider.get(), this.mesoEventApiProvider.get(), this.dispatcherProvider.get());
    }
}
