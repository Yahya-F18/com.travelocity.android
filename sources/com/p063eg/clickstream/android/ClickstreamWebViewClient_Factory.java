package com.p063eg.clickstream.android;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamWebViewClient_Factory implements InterfaceC86007c<ClickstreamWebViewClient> {
    private final InterfaceC83974a<ClickstreamWebviewDecorator> webviewDecoratorProvider;

    public ClickstreamWebViewClient_Factory(InterfaceC83974a<ClickstreamWebviewDecorator> interfaceC83974a) {
        this.webviewDecoratorProvider = interfaceC83974a;
    }

    public static ClickstreamWebViewClient_Factory create(InterfaceC83974a<ClickstreamWebviewDecorator> interfaceC83974a) {
        return new ClickstreamWebViewClient_Factory(interfaceC83974a);
    }

    public static ClickstreamWebViewClient newInstance(ClickstreamWebviewDecorator clickstreamWebviewDecorator) {
        return new ClickstreamWebViewClient(clickstreamWebviewDecorator);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamWebViewClient get() {
        return newInstance(this.webviewDecoratorProvider.get());
    }
}
