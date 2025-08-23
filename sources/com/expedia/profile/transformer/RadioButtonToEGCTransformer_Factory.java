package com.expedia.profile.transformer;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.profile.utils.AnalyticsHolder;
import com.expedia.profile.utils.InputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RadioButtonToEGCTransformer_Factory implements InterfaceC86007c<RadioButtonToEGCTransformer> {
    private final InterfaceC83974a<AnalyticsHolder> analyticsHolderProvider;
    private final InterfaceC83974a<InputHolder> inputHolderProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public RadioButtonToEGCTransformer_Factory(InterfaceC83974a<InputHolder> interfaceC83974a, InterfaceC83974a<AnalyticsHolder> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.inputHolderProvider = interfaceC83974a;
        this.analyticsHolderProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static RadioButtonToEGCTransformer_Factory create(InterfaceC83974a<InputHolder> interfaceC83974a, InterfaceC83974a<AnalyticsHolder> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new RadioButtonToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static RadioButtonToEGCTransformer newInstance(InputHolder inputHolder, AnalyticsHolder analyticsHolder, TnLEvaluator tnLEvaluator) {
        return new RadioButtonToEGCTransformer(inputHolder, analyticsHolder, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public RadioButtonToEGCTransformer get() {
        return newInstance(this.inputHolderProvider.get(), this.analyticsHolderProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
