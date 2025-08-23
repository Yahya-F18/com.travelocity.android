package com.expedia.bookings.privacy.gdpr.consent.activity;

import androidx.view.C4095g1;
import androidx.view.InterfaceC4147w;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class TcfActivity_MembersInjector implements InterfaceC53110b<TcfActivity> {
    private final InterfaceC83974a<OTPublishersHeadlessSDK> otSdkProvider;
    private final InterfaceC83974a<OTEventListener> tcfEventListenerProvider;
    private final InterfaceC83974a<InterfaceC4147w> tcfLifecycleObserverProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TcfActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<OTPublishersHeadlessSDK> interfaceC83974a2, InterfaceC83974a<InterfaceC4147w> interfaceC83974a3, InterfaceC83974a<OTEventListener> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.otSdkProvider = interfaceC83974a2;
        this.tcfLifecycleObserverProvider = interfaceC83974a3;
        this.tcfEventListenerProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<TcfActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<OTPublishersHeadlessSDK> interfaceC83974a2, InterfaceC83974a<InterfaceC4147w> interfaceC83974a3, InterfaceC83974a<OTEventListener> interfaceC83974a4) {
        return new TcfActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectOtSdk(TcfActivity tcfActivity, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        tcfActivity.otSdk = oTPublishersHeadlessSDK;
    }

    public static void injectTcfEventListener(TcfActivity tcfActivity, OTEventListener oTEventListener) {
        tcfActivity.tcfEventListener = oTEventListener;
    }

    public static void injectTcfLifecycleObserver(TcfActivity tcfActivity, InterfaceC4147w interfaceC4147w) {
        tcfActivity.tcfLifecycleObserver = interfaceC4147w;
    }

    public static void injectViewModelFactory(TcfActivity tcfActivity, C4095g1.c cVar) {
        tcfActivity.viewModelFactory = cVar;
    }

    public void injectMembers(TcfActivity tcfActivity) {
        injectViewModelFactory(tcfActivity, this.viewModelFactoryProvider.get());
        injectOtSdk(tcfActivity, this.otSdkProvider.get());
        injectTcfLifecycleObserver(tcfActivity, this.tcfLifecycleObserverProvider.get());
        injectTcfEventListener(tcfActivity, this.tcfEventListenerProvider.get());
    }
}
