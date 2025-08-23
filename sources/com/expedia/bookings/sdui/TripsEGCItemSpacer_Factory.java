package com.expedia.bookings.sdui;

import android.content.res.Resources;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import j23.C36070l;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEGCItemSpacer_Factory implements InterfaceC86007c<TripsEGCItemSpacer> {
    private final InterfaceC83974a<Integer> bottomSpaceProvider;
    private final InterfaceC83974a<Boolean> enableGridLayoutProvider;
    private final InterfaceC83974a<Boolean> isTlAdaptiveLayoutExpEnabledProvider;
    private final InterfaceC83974a<C36070l> recyclerViewAdapterProvider;
    private final InterfaceC83974a<Resources> resourcesProvider;
    private final InterfaceC83974a<ScreenDimensionSource> screenDimensionSourceProvider;

    public TripsEGCItemSpacer_Factory(InterfaceC83974a<Resources> interfaceC83974a, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<C36070l> interfaceC83974a4, InterfaceC83974a<Boolean> interfaceC83974a5, InterfaceC83974a<Boolean> interfaceC83974a6) {
        this.resourcesProvider = interfaceC83974a;
        this.screenDimensionSourceProvider = interfaceC83974a2;
        this.bottomSpaceProvider = interfaceC83974a3;
        this.recyclerViewAdapterProvider = interfaceC83974a4;
        this.enableGridLayoutProvider = interfaceC83974a5;
        this.isTlAdaptiveLayoutExpEnabledProvider = interfaceC83974a6;
    }

    public static TripsEGCItemSpacer_Factory create(InterfaceC83974a<Resources> interfaceC83974a, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<C36070l> interfaceC83974a4, InterfaceC83974a<Boolean> interfaceC83974a5, InterfaceC83974a<Boolean> interfaceC83974a6) {
        return new TripsEGCItemSpacer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripsEGCItemSpacer newInstance(Resources resources, ScreenDimensionSource screenDimensionSource, Integer num, C36070l c36070l, Boolean bool, boolean z14) {
        return new TripsEGCItemSpacer(resources, screenDimensionSource, num, c36070l, bool, z14);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEGCItemSpacer get() {
        return newInstance(this.resourcesProvider.get(), this.screenDimensionSourceProvider.get(), this.bottomSpaceProvider.get(), this.recyclerViewAdapterProvider.get(), this.enableGridLayoutProvider.get(), this.isTlAdaptiveLayoutExpEnabledProvider.get().booleanValue());
    }
}
