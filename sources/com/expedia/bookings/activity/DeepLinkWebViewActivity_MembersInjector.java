package com.expedia.bookings.activity;

import com.expedia.p148vm.launch.DeepLinkWebViewActivityViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class DeepLinkWebViewActivity_MembersInjector implements InterfaceC53110b<DeepLinkWebViewActivity> {
    private final InterfaceC83974a<DeepLinkWebViewActivityViewModel> p0Provider;

    public DeepLinkWebViewActivity_MembersInjector(InterfaceC83974a<DeepLinkWebViewActivityViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<DeepLinkWebViewActivity> create(InterfaceC83974a<DeepLinkWebViewActivityViewModel> interfaceC83974a) {
        return new DeepLinkWebViewActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(DeepLinkWebViewActivity deepLinkWebViewActivity, DeepLinkWebViewActivityViewModel deepLinkWebViewActivityViewModel) {
        deepLinkWebViewActivity.setViewModel(deepLinkWebViewActivityViewModel);
    }

    public void injectMembers(DeepLinkWebViewActivity deepLinkWebViewActivity) {
        injectSetViewModel(deepLinkWebViewActivity, this.p0Provider.get());
    }
}
