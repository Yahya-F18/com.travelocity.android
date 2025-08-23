package com.expedia.flights.fdo.p115di;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.fdo.di.JourneySummaryDetailsModule_ProvideJourneySummaryDetailsViewModelFactory */
/* loaded from: classes5.dex */
public final class C14459x11c62478 implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<JourneySummaryDetailsViewModelImpl> implProvider;
    private final JourneySummaryDetailsModule module;

    public C14459x11c62478(JourneySummaryDetailsModule journeySummaryDetailsModule, InterfaceC83974a<JourneySummaryDetailsViewModelImpl> interfaceC83974a) {
        this.module = journeySummaryDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14459x11c62478 create(JourneySummaryDetailsModule journeySummaryDetailsModule, InterfaceC83974a<JourneySummaryDetailsViewModelImpl> interfaceC83974a) {
        return new C14459x11c62478(journeySummaryDetailsModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideJourneySummaryDetailsViewModel(JourneySummaryDetailsModule journeySummaryDetailsModule, JourneySummaryDetailsViewModelImpl journeySummaryDetailsViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(journeySummaryDetailsModule.provideJourneySummaryDetailsViewModel(journeySummaryDetailsViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideJourneySummaryDetailsViewModel(this.module, this.implProvider.get());
    }
}
