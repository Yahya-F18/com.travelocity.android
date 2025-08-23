package com.expedia.bookings.launch.mojo;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.mojo.MojoRemoteDataSource;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MojoActionHandlerImpl_Factory implements InterfaceC86007c<MojoActionHandlerImpl> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<MojoRemoteDataSource> mojoRemoteDataSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public MojoActionHandlerImpl_Factory(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<MojoRemoteDataSource> interfaceC83974a3) {
        this.clickstreamTrackerProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.mojoRemoteDataSourceProvider = interfaceC83974a3;
    }

    public static MojoActionHandlerImpl_Factory create(InterfaceC83974a<Tracker> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<MojoRemoteDataSource> interfaceC83974a3) {
        return new MojoActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static MojoActionHandlerImpl newInstance(Tracker tracker, SystemEventLogger systemEventLogger, MojoRemoteDataSource mojoRemoteDataSource) {
        return new MojoActionHandlerImpl(tracker, systemEventLogger, mojoRemoteDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public MojoActionHandlerImpl get() {
        return newInstance(this.clickstreamTrackerProvider.get(), this.systemEventLoggerProvider.get(), this.mojoRemoteDataSourceProvider.get());
    }
}
