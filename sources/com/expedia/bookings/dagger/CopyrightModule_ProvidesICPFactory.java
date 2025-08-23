package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.profile.transformer.upComposeElements.IcpInformation;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CopyrightModule_ProvidesICPFactory implements InterfaceC86007c<IcpInformation> {
    private final InterfaceC83974a<Context> contextProvider;
    private final CopyrightModule module;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public CopyrightModule_ProvidesICPFactory(CopyrightModule copyrightModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.module = copyrightModule;
        this.contextProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static CopyrightModule_ProvidesICPFactory create(CopyrightModule copyrightModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new CopyrightModule_ProvidesICPFactory(copyrightModule, interfaceC83974a, interfaceC83974a2);
    }

    public static IcpInformation providesICP(CopyrightModule copyrightModule, Context context, PointOfSaleSource pointOfSaleSource) {
        return copyrightModule.providesICP(context, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public IcpInformation get() {
        return providesICP(this.module, this.contextProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
