package com.expedia.profile.transformer;

import com.expedia.profile.personalinfo.EventHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ButtonToEGCTransformer_Factory implements InterfaceC86007c<ButtonToEGCTransformer> {
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;

    public ButtonToEGCTransformer_Factory(InterfaceC83974a<EventHandler> interfaceC83974a) {
        this.eventHandlerProvider = interfaceC83974a;
    }

    public static ButtonToEGCTransformer_Factory create(InterfaceC83974a<EventHandler> interfaceC83974a) {
        return new ButtonToEGCTransformer_Factory(interfaceC83974a);
    }

    public static ButtonToEGCTransformer newInstance(EventHandler eventHandler) {
        return new ButtonToEGCTransformer(eventHandler);
    }

    @Override // xt3.InterfaceC83974a
    public ButtonToEGCTransformer get() {
        return newInstance(this.eventHandlerProvider.get());
    }
}
