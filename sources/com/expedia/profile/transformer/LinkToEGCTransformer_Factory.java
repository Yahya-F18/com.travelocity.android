package com.expedia.profile.transformer;

import com.expedia.profile.personalinfo.EventHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LinkToEGCTransformer_Factory implements InterfaceC86007c<LinkToEGCTransformer> {
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;

    public LinkToEGCTransformer_Factory(InterfaceC83974a<EventHandler> interfaceC83974a) {
        this.eventHandlerProvider = interfaceC83974a;
    }

    public static LinkToEGCTransformer_Factory create(InterfaceC83974a<EventHandler> interfaceC83974a) {
        return new LinkToEGCTransformer_Factory(interfaceC83974a);
    }

    public static LinkToEGCTransformer newInstance(EventHandler eventHandler) {
        return new LinkToEGCTransformer(eventHandler);
    }

    @Override // xt3.InterfaceC83974a
    public LinkToEGCTransformer get() {
        return newInstance(this.eventHandlerProvider.get());
    }
}
