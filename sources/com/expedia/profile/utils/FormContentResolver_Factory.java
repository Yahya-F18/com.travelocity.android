package com.expedia.profile.utils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.fragment.NavigationFlowProvider;
import com.expedia.profile.personalinfo.EGCItemsFlowProvider;
import com.expedia.profile.transformer.ElementsToEGCItemsResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormContentResolver_Factory implements InterfaceC86007c<FormContentResolver> {
    private final InterfaceC83974a<Integer> bottomSheetActionProvider;
    private final InterfaceC83974a<ElementsToEGCItemsResolver> elementsResolverProvider;
    private final InterfaceC83974a<EGCItemsFlowProvider> flowProvider;
    private final InterfaceC83974a<NavigationFlowProvider> navigationFlowProvider;
    private final InterfaceC83974a<Integer> pushActionProvider;
    private final InterfaceC83974a<SDUiDialogFlowProvider> sdUiDialogFlowProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<UnhandledFragmentSystemEvent> systemEventProvider;

    public FormContentResolver_Factory(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a2, InterfaceC83974a<SDUiDialogFlowProvider> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<UnhandledFragmentSystemEvent> interfaceC83974a5, InterfaceC83974a<NavigationFlowProvider> interfaceC83974a6, InterfaceC83974a<Integer> interfaceC83974a7, InterfaceC83974a<Integer> interfaceC83974a8) {
        this.elementsResolverProvider = interfaceC83974a;
        this.flowProvider = interfaceC83974a2;
        this.sdUiDialogFlowProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
        this.systemEventProvider = interfaceC83974a5;
        this.navigationFlowProvider = interfaceC83974a6;
        this.pushActionProvider = interfaceC83974a7;
        this.bottomSheetActionProvider = interfaceC83974a8;
    }

    public static FormContentResolver_Factory create(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a2, InterfaceC83974a<SDUiDialogFlowProvider> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<UnhandledFragmentSystemEvent> interfaceC83974a5, InterfaceC83974a<NavigationFlowProvider> interfaceC83974a6, InterfaceC83974a<Integer> interfaceC83974a7, InterfaceC83974a<Integer> interfaceC83974a8) {
        return new FormContentResolver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static FormContentResolver newInstance(ElementsToEGCItemsResolver elementsToEGCItemsResolver, EGCItemsFlowProvider eGCItemsFlowProvider, SDUiDialogFlowProvider sDUiDialogFlowProvider, SystemEventLogger systemEventLogger, UnhandledFragmentSystemEvent unhandledFragmentSystemEvent, NavigationFlowProvider navigationFlowProvider, int i14, int i15) {
        return new FormContentResolver(elementsToEGCItemsResolver, eGCItemsFlowProvider, sDUiDialogFlowProvider, systemEventLogger, unhandledFragmentSystemEvent, navigationFlowProvider, i14, i15);
    }

    @Override // xt3.InterfaceC83974a
    public FormContentResolver get() {
        return newInstance(this.elementsResolverProvider.get(), this.flowProvider.get(), this.sdUiDialogFlowProvider.get(), this.systemEventLoggerProvider.get(), this.systemEventProvider.get(), this.navigationFlowProvider.get(), this.pushActionProvider.get().intValue(), this.bottomSheetActionProvider.get().intValue());
    }
}
