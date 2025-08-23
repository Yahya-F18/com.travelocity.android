package com.expedia.bookings.androidcommon.onetrust;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneTrustModule_ProvidesOTPublishersHeadlessSDKFactory implements InterfaceC86007c<OTPublishersHeadlessSDK> {
    private final InterfaceC83974a<Context> contextProvider;
    private final OneTrustModule module;

    public OneTrustModule_ProvidesOTPublishersHeadlessSDKFactory(OneTrustModule oneTrustModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = oneTrustModule;
        this.contextProvider = interfaceC83974a;
    }

    public static OneTrustModule_ProvidesOTPublishersHeadlessSDKFactory create(OneTrustModule oneTrustModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new OneTrustModule_ProvidesOTPublishersHeadlessSDKFactory(oneTrustModule, interfaceC83974a);
    }

    public static OTPublishersHeadlessSDK providesOTPublishersHeadlessSDK(OneTrustModule oneTrustModule, Context context) {
        return (OTPublishersHeadlessSDK) C86010f.m270122e(oneTrustModule.providesOTPublishersHeadlessSDK(context));
    }

    @Override // xt3.InterfaceC83974a
    public OTPublishersHeadlessSDK get() {
        return providesOTPublishersHeadlessSDK(this.module, this.contextProvider.get());
    }
}
