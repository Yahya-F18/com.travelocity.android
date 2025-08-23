package com.expedia.profile.transformer;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.profile.personalinfo.EventHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SlimCardToEGCTransformer_Factory implements InterfaceC86007c<SlimCardToEGCTransformer> {
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;

    public SlimCardToEGCTransformer_Factory(InterfaceC83974a<EventHandler> interfaceC83974a, InterfaceC83974a<ResourceFinder> interfaceC83974a2) {
        this.eventHandlerProvider = interfaceC83974a;
        this.resourceFinderProvider = interfaceC83974a2;
    }

    public static SlimCardToEGCTransformer_Factory create(InterfaceC83974a<EventHandler> interfaceC83974a, InterfaceC83974a<ResourceFinder> interfaceC83974a2) {
        return new SlimCardToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SlimCardToEGCTransformer newInstance(EventHandler eventHandler, ResourceFinder resourceFinder) {
        return new SlimCardToEGCTransformer(eventHandler, resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public SlimCardToEGCTransformer get() {
        return newInstance(this.eventHandlerProvider.get(), this.resourceFinderProvider.get());
    }
}
