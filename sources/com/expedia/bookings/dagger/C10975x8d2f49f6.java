package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NetworkDataSourceModule_ProvideCurrentLocationSuggestionObservableFactory */
/* loaded from: classes4.dex */
public final class C10975x8d2f49f6 implements InterfaceC86007c<AbstractC80849q<SuggestionV4>> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServicesProvider;

    public C10975x8d2f49f6(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3) {
        this.posInfoProvider = interfaceC83974a;
        this.suggestionServicesProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
    }

    public static C10975x8d2f49f6 create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3) {
        return new C10975x8d2f49f6(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AbstractC80849q<SuggestionV4> provideCurrentLocationSuggestionObservable(IPOSInfoProvider iPOSInfoProvider, ISuggestionV4Services iSuggestionV4Services, Context context) {
        return (AbstractC80849q) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideCurrentLocationSuggestionObservable(iPOSInfoProvider, iSuggestionV4Services, context));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<SuggestionV4> get() {
        return provideCurrentLocationSuggestionObservable(this.posInfoProvider.get(), this.suggestionServicesProvider.get(), this.contextProvider.get());
    }
}
