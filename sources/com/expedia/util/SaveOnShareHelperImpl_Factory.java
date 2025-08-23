package com.expedia.util;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SaveOnShareHelperImpl_Factory implements InterfaceC86007c<SaveOnShareHelperImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SaveOnShareHelperImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SaveOnShareHelperImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SaveOnShareHelperImpl_Factory(interfaceC83974a);
    }

    public static SaveOnShareHelperImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new SaveOnShareHelperImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SaveOnShareHelperImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
