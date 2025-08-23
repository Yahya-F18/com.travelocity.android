package com.expedia.bookings.androidcommon.onetrust;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneTrustSdkLoaderImpl_Factory implements InterfaceC86007c<OneTrustSdkLoaderImpl> {
    private final InterfaceC83974a<String> appIdProvider;
    private final InterfaceC83974a<OneTrustTraceProvider> oneTrustTraceProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<OTPublishersHeadlessSDK> sdkProvider;

    public OneTrustSdkLoaderImpl_Factory(InterfaceC83974a<OTPublishersHeadlessSDK> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<OneTrustTraceProvider> interfaceC83974a4) {
        this.sdkProvider = interfaceC83974a;
        this.posSourceProvider = interfaceC83974a2;
        this.appIdProvider = interfaceC83974a3;
        this.oneTrustTraceProvider = interfaceC83974a4;
    }

    public static OneTrustSdkLoaderImpl_Factory create(InterfaceC83974a<OTPublishersHeadlessSDK> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<OneTrustTraceProvider> interfaceC83974a4) {
        return new OneTrustSdkLoaderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OneTrustSdkLoaderImpl newInstance(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, PointOfSaleSource pointOfSaleSource, String str, OneTrustTraceProvider oneTrustTraceProvider) {
        return new OneTrustSdkLoaderImpl(oTPublishersHeadlessSDK, pointOfSaleSource, str, oneTrustTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public OneTrustSdkLoaderImpl get() {
        return newInstance(this.sdkProvider.get(), this.posSourceProvider.get(), this.appIdProvider.get(), this.oneTrustTraceProvider.get());
    }
}
