package com.expedia.profile.transformer;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.profile.flightpreferences.AirportTypeaheadFragmentLauncher;
import com.expedia.profile.utils.InputHolder;
import com.expedia.profile.utils.TypeaheadFlowProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TypeaheadToEGCTransformer_Factory implements InterfaceC86007c<TypeaheadToEGCTransformer> {
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<InputHolder> inputHolderProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<AirportTypeaheadFragmentLauncher> launcherProvider;
    private final InterfaceC83974a<TypeaheadFlowProvider> typeaheadFlowProvider;

    public TypeaheadToEGCTransformer_Factory(InterfaceC83974a<TypeaheadFlowProvider> interfaceC83974a, InterfaceC83974a<AirportTypeaheadFragmentLauncher> interfaceC83974a2, InterfaceC83974a<InputHolder> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        this.typeaheadFlowProvider = interfaceC83974a;
        this.launcherProvider = interfaceC83974a2;
        this.inputHolderProvider = interfaceC83974a3;
        this.coroutineHelperProvider = interfaceC83974a4;
        this.ioCoroutineDispatcherProvider = interfaceC83974a5;
    }

    public static TypeaheadToEGCTransformer_Factory create(InterfaceC83974a<TypeaheadFlowProvider> interfaceC83974a, InterfaceC83974a<AirportTypeaheadFragmentLauncher> interfaceC83974a2, InterfaceC83974a<InputHolder> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        return new TypeaheadToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TypeaheadToEGCTransformer newInstance(TypeaheadFlowProvider typeaheadFlowProvider, AirportTypeaheadFragmentLauncher airportTypeaheadFragmentLauncher, InputHolder inputHolder, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0) {
        return new TypeaheadToEGCTransformer(typeaheadFlowProvider, airportTypeaheadFragmentLauncher, inputHolder, coroutineHelper, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public TypeaheadToEGCTransformer get() {
        return newInstance(this.typeaheadFlowProvider.get(), this.launcherProvider.get(), this.inputHolderProvider.get(), this.coroutineHelperProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
