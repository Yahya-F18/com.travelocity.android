package com.expedia.profile.transformer;

import com.expedia.profile.personalinfo.EventHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class VerticalComponentToEGCTransformer_Factory implements InterfaceC86007c<VerticalComponentToEGCTransformer> {
    private final InterfaceC83974a<ElementsToEGCItemsResolver> elementsToItemsResolverProvider;
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;

    public VerticalComponentToEGCTransformer_Factory(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<EventHandler> interfaceC83974a2) {
        this.elementsToItemsResolverProvider = interfaceC83974a;
        this.eventHandlerProvider = interfaceC83974a2;
    }

    public static VerticalComponentToEGCTransformer_Factory create(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<EventHandler> interfaceC83974a2) {
        return new VerticalComponentToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static VerticalComponentToEGCTransformer newInstance(ElementsToEGCItemsResolver elementsToEGCItemsResolver, EventHandler eventHandler) {
        return new VerticalComponentToEGCTransformer(elementsToEGCItemsResolver, eventHandler);
    }

    @Override // xt3.InterfaceC83974a
    public VerticalComponentToEGCTransformer get() {
        return newInstance(this.elementsToItemsResolverProvider.get(), this.eventHandlerProvider.get());
    }
}
