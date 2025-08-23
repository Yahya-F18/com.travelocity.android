package com.expedia.bookings.launch.incentives;

import android.content.SharedPreferences;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class IncentivesProvider_Factory implements InterfaceC86007c<IncentivesProvider> {
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public IncentivesProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        this.tnlEvaluatorProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
    }

    public static IncentivesProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2) {
        return new IncentivesProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static IncentivesProvider newInstance(TnLEvaluator tnLEvaluator, SharedPreferences sharedPreferences) {
        return new IncentivesProvider(tnLEvaluator, sharedPreferences);
    }

    @Override // xt3.InterfaceC83974a
    public IncentivesProvider get() {
        return newInstance(this.tnlEvaluatorProvider.get(), this.sharedPreferencesProvider.get());
    }
}
