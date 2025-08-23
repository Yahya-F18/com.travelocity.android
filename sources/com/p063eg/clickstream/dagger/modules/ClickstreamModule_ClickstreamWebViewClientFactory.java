package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.android.ClickstreamWebViewClient;
import com.p063eg.clickstream.android.ClickstreamWebviewDecorator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_ClickstreamWebViewClientFactory implements InterfaceC86007c<ClickstreamWebViewClient> {
    private final InterfaceC83974a<ClickstreamWebviewDecorator> decoratorProvider;
    private final ClickstreamModule module;

    public ClickstreamModule_ClickstreamWebViewClientFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<ClickstreamWebviewDecorator> interfaceC83974a) {
        this.module = clickstreamModule;
        this.decoratorProvider = interfaceC83974a;
    }

    public static ClickstreamWebViewClient clickstreamWebViewClient(ClickstreamModule clickstreamModule, ClickstreamWebviewDecorator clickstreamWebviewDecorator) {
        return (ClickstreamWebViewClient) C86010f.m270122e(clickstreamModule.clickstreamWebViewClient(clickstreamWebviewDecorator));
    }

    public static ClickstreamModule_ClickstreamWebViewClientFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<ClickstreamWebviewDecorator> interfaceC83974a) {
        return new ClickstreamModule_ClickstreamWebViewClientFactory(clickstreamModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamWebViewClient get() {
        return clickstreamWebViewClient(this.module, this.decoratorProvider.get());
    }
}
