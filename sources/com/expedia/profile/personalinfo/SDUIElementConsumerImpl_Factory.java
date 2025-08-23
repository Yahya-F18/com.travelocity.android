package com.expedia.profile.personalinfo;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.transformer.ElementsToEGCItemsResolver;
import com.expedia.profile.utils.FormContentResolver;
import com.expedia.profile.utils.UnhandledFragmentSystemEvent;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SDUIElementConsumerImpl_Factory implements InterfaceC86007c<SDUIElementConsumerImpl> {
    private final InterfaceC83974a<ElementsToEGCItemsResolver> elementsResolverProvider;
    private final InterfaceC83974a<EGCItemsFlowProvider> flowProvider;
    private final InterfaceC83974a<FormContentResolver> formContentResolverProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<UnhandledFragmentSystemEvent> systemEventProvider;

    public SDUIElementConsumerImpl_Factory(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a2, InterfaceC83974a<FormContentResolver> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<UnhandledFragmentSystemEvent> interfaceC83974a5) {
        this.elementsResolverProvider = interfaceC83974a;
        this.flowProvider = interfaceC83974a2;
        this.formContentResolverProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
        this.systemEventProvider = interfaceC83974a5;
    }

    public static SDUIElementConsumerImpl_Factory create(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a2, InterfaceC83974a<FormContentResolver> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<UnhandledFragmentSystemEvent> interfaceC83974a5) {
        return new SDUIElementConsumerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static SDUIElementConsumerImpl newInstance(ElementsToEGCItemsResolver elementsToEGCItemsResolver, EGCItemsFlowProvider eGCItemsFlowProvider, FormContentResolver formContentResolver, SystemEventLogger systemEventLogger, UnhandledFragmentSystemEvent unhandledFragmentSystemEvent) {
        return new SDUIElementConsumerImpl(elementsToEGCItemsResolver, eGCItemsFlowProvider, formContentResolver, systemEventLogger, unhandledFragmentSystemEvent);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIElementConsumerImpl get() {
        return newInstance(this.elementsResolverProvider.get(), this.flowProvider.get(), this.formContentResolverProvider.get(), this.systemEventLoggerProvider.get(), this.systemEventProvider.get());
    }
}
