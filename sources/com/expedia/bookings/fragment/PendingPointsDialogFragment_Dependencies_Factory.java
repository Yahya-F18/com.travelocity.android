package com.expedia.bookings.fragment;

import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PendingPointsDialogFragment_Dependencies_Factory implements InterfaceC86007c<PendingPointsDialogFragment.Dependencies> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PendingPointsDialogFragment_Dependencies_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static PendingPointsDialogFragment_Dependencies_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new PendingPointsDialogFragment_Dependencies_Factory(interfaceC83974a);
    }

    public static PendingPointsDialogFragment.Dependencies newInstance(TnLEvaluator tnLEvaluator) {
        return new PendingPointsDialogFragment.Dependencies(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PendingPointsDialogFragment.Dependencies get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
