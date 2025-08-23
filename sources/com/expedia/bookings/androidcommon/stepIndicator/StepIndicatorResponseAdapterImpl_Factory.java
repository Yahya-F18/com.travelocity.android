package com.expedia.bookings.androidcommon.stepIndicator;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StepIndicatorResponseAdapterImpl_Factory implements InterfaceC86007c<StepIndicatorResponseAdapterImpl> {
    private final InterfaceC83974a<NamedDrawableFinder> drawableFinderProvider;

    public StepIndicatorResponseAdapterImpl_Factory(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        this.drawableFinderProvider = interfaceC83974a;
    }

    public static StepIndicatorResponseAdapterImpl_Factory create(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        return new StepIndicatorResponseAdapterImpl_Factory(interfaceC83974a);
    }

    public static StepIndicatorResponseAdapterImpl newInstance(NamedDrawableFinder namedDrawableFinder) {
        return new StepIndicatorResponseAdapterImpl(namedDrawableFinder);
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorResponseAdapterImpl get() {
        return newInstance(this.drawableFinderProvider.get());
    }
}
