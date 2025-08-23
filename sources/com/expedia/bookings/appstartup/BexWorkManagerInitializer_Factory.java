package com.expedia.bookings.appstartup;

import androidx.work.AbstractC4905h0;
import com.expedia.bookings.work.OneTimeWorkRequestBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BexWorkManagerInitializer_Factory implements InterfaceC86007c<BexWorkManagerInitializer> {
    private final InterfaceC83974a<OneTimeWorkRequestBuilderSource> oneTimeWorkRequestBuilderProvider;
    private final InterfaceC83974a<AbstractC4905h0> workManagerProvider;

    public BexWorkManagerInitializer_Factory(InterfaceC83974a<AbstractC4905h0> interfaceC83974a, InterfaceC83974a<OneTimeWorkRequestBuilderSource> interfaceC83974a2) {
        this.workManagerProvider = interfaceC83974a;
        this.oneTimeWorkRequestBuilderProvider = interfaceC83974a2;
    }

    public static BexWorkManagerInitializer_Factory create(InterfaceC83974a<AbstractC4905h0> interfaceC83974a, InterfaceC83974a<OneTimeWorkRequestBuilderSource> interfaceC83974a2) {
        return new BexWorkManagerInitializer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BexWorkManagerInitializer newInstance(AbstractC4905h0 abstractC4905h0, OneTimeWorkRequestBuilderSource oneTimeWorkRequestBuilderSource) {
        return new BexWorkManagerInitializer(abstractC4905h0, oneTimeWorkRequestBuilderSource);
    }

    @Override // xt3.InterfaceC83974a
    public BexWorkManagerInitializer get() {
        return newInstance(this.workManagerProvider.get(), this.oneTimeWorkRequestBuilderProvider.get());
    }
}
