package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideCheckoutKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public ScreenKeyComponentsModule_ProvideCheckoutKeyComponentsFactory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlEvaluatorProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideCheckoutKeyComponentsFactory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideCheckoutKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideCheckoutKeyComponents(TnLEvaluator tnLEvaluator) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCheckoutKeyComponents(tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCheckoutKeyComponents(this.tnlEvaluatorProvider.get());
    }
}
