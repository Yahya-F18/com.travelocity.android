package com.expedia.profile.transformer.toComposables;

import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ButtonToComposableTransformer_Factory implements InterfaceC86007c<ButtonToComposableTransformer> {
    private final InterfaceC83974a<EventHandler> handlerProvider;
    private final InterfaceC83974a<ScreenLoaderFlowProvider> loaderFlowProvider;

    public ButtonToComposableTransformer_Factory(InterfaceC83974a<EventHandler> interfaceC83974a, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a2) {
        this.handlerProvider = interfaceC83974a;
        this.loaderFlowProvider = interfaceC83974a2;
    }

    public static ButtonToComposableTransformer_Factory create(InterfaceC83974a<EventHandler> interfaceC83974a, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a2) {
        return new ButtonToComposableTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ButtonToComposableTransformer newInstance(EventHandler eventHandler, ScreenLoaderFlowProvider screenLoaderFlowProvider) {
        return new ButtonToComposableTransformer(eventHandler, screenLoaderFlowProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ButtonToComposableTransformer get() {
        return newInstance(this.handlerProvider.get(), this.loaderFlowProvider.get());
    }
}
