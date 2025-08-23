package com.expedia.bookings.survey;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.qualtrics.digital.Qualtrics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class QualtricsInitializer_Factory implements InterfaceC86007c<QualtricsInitializer> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<Qualtrics> qualtricsProvider;

    public QualtricsInitializer_Factory(InterfaceC83974a<Qualtrics> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        this.qualtricsProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
    }

    public static QualtricsInitializer_Factory create(InterfaceC83974a<Qualtrics> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        return new QualtricsInitializer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static QualtricsInitializer newInstance(Qualtrics qualtrics, BuildConfigProvider buildConfigProvider) {
        return new QualtricsInitializer(qualtrics, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public QualtricsInitializer get() {
        return newInstance(this.qualtricsProvider.get(), this.buildConfigProvider.get());
    }
}
