package com.expedia.profile.mobilenumberverification;

import androidx.view.C4095g1;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.webview.WebviewBuilderSource;
import mr3.InterfaceC53110b;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class MobileNumberVerificationFragment_MembersInjector implements InterfaceC53110b<MobileNumberVerificationFragment> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public MobileNumberVerificationFragment_MembersInjector(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC74589u> interfaceC83974a4) {
        this.contextInputProvider = interfaceC83974a;
        this.webviewBuilderSourceProvider = interfaceC83974a2;
        this.viewModelFactoryProvider = interfaceC83974a3;
        this.telemetryProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<MobileNumberVerificationFragment> create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC74589u> interfaceC83974a4) {
        return new MobileNumberVerificationFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectContextInputProvider(MobileNumberVerificationFragment mobileNumberVerificationFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        mobileNumberVerificationFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectTelemetryProvider(MobileNumberVerificationFragment mobileNumberVerificationFragment, InterfaceC74589u interfaceC74589u) {
        mobileNumberVerificationFragment.telemetryProvider = interfaceC74589u;
    }

    public static void injectViewModelFactory(MobileNumberVerificationFragment mobileNumberVerificationFragment, C4095g1.c cVar) {
        mobileNumberVerificationFragment.viewModelFactory = cVar;
    }

    public static void injectWebviewBuilderSource(MobileNumberVerificationFragment mobileNumberVerificationFragment, WebviewBuilderSource webviewBuilderSource) {
        mobileNumberVerificationFragment.webviewBuilderSource = webviewBuilderSource;
    }

    public void injectMembers(MobileNumberVerificationFragment mobileNumberVerificationFragment) {
        injectContextInputProvider(mobileNumberVerificationFragment, this.contextInputProvider.get());
        injectWebviewBuilderSource(mobileNumberVerificationFragment, this.webviewBuilderSourceProvider.get());
        injectViewModelFactory(mobileNumberVerificationFragment, this.viewModelFactoryProvider.get());
        injectTelemetryProvider(mobileNumberVerificationFragment, this.telemetryProvider.get());
    }
}
