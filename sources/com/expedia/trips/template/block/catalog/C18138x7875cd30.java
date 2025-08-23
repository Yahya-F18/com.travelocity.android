package com.expedia.trips.template.block.catalog;

import com.expedia.trips.template.block.catalog.TripItineraryBlock_ItinBuilderPrefetcherViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.template.block.catalog.TripItineraryBlock_ItinBuilderPrefetcherViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18138x7875cd30 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.template.block.catalog.TripItineraryBlock_ItinBuilderPrefetcherViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18138x7875cd30 INSTANCE = new C18138x7875cd30();

        private InstanceHolder() {
        }
    }

    public static C18138x7875cd30 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripItineraryBlock_ItinBuilderPrefetcherViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
