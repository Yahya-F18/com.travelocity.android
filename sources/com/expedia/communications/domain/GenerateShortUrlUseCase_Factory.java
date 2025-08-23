package com.expedia.communications.domain;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.util.LinkProperties;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GenerateShortUrlUseCase_Factory implements InterfaceC86007c<GenerateShortUrlUseCase> {
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;
    private final InterfaceC83974a<String> brandProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public GenerateShortUrlUseCase_Factory(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<String> interfaceC83974a6) {
        this.linkPropertiesProvider = interfaceC83974a;
        this.branchUniversalObjectProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
        this.pointOfSaleSourceProvider = interfaceC83974a5;
        this.brandProvider = interfaceC83974a6;
    }

    public static GenerateShortUrlUseCase_Factory create(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<String> interfaceC83974a6) {
        return new GenerateShortUrlUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static GenerateShortUrlUseCase newInstance(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, Context context, DeviceUserAgentIdProvider deviceUserAgentIdProvider, PointOfSaleSource pointOfSaleSource, String str) {
        return new GenerateShortUrlUseCase(interfaceC83974a, interfaceC83974a2, context, deviceUserAgentIdProvider, pointOfSaleSource, str);
    }

    @Override // xt3.InterfaceC83974a
    public GenerateShortUrlUseCase get() {
        return newInstance(this.linkPropertiesProvider, this.branchUniversalObjectProvider, this.contextProvider.get(), this.deviceUserAgentIdProvider.get(), this.pointOfSaleSourceProvider.get(), this.brandProvider.get());
    }
}
