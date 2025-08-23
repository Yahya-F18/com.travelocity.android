package com.expedia.bookings.dagger;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.stories.DestinationCTA;
import com.expedia.bookings.stories.HotelCTA;
import com.expedia.bookings.stories.StoryCTA;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class StoriesModule_ProvideCTAFactory implements InterfaceC86007c<StoryCTA> {
    private final InterfaceC83974a<DestinationCTA> destinationCTAProvider;
    private final InterfaceC83974a<HotelCTA> hotelCTAProvider;
    private final StoriesModule module;
    private final InterfaceC83974a<TnLMVTValue> storiesTnLProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public StoriesModule_ProvideCTAFactory(StoriesModule storiesModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<HotelCTA> interfaceC83974a2, InterfaceC83974a<DestinationCTA> interfaceC83974a3, InterfaceC83974a<TnLMVTValue> interfaceC83974a4) {
        this.module = storiesModule;
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.hotelCTAProvider = interfaceC83974a2;
        this.destinationCTAProvider = interfaceC83974a3;
        this.storiesTnLProvider = interfaceC83974a4;
    }

    public static StoriesModule_ProvideCTAFactory create(StoriesModule storiesModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<HotelCTA> interfaceC83974a2, InterfaceC83974a<DestinationCTA> interfaceC83974a3, InterfaceC83974a<TnLMVTValue> interfaceC83974a4) {
        return new StoriesModule_ProvideCTAFactory(storiesModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static StoryCTA provideCTA(StoriesModule storiesModule, TnLEvaluator tnLEvaluator, HotelCTA hotelCTA, DestinationCTA destinationCTA, TnLMVTValue tnLMVTValue) {
        return (StoryCTA) C86010f.m270122e(storiesModule.provideCTA(tnLEvaluator, hotelCTA, destinationCTA, tnLMVTValue));
    }

    @Override // xt3.InterfaceC83974a
    public StoryCTA get() {
        return provideCTA(this.module, this.tnLEvaluatorProvider.get(), this.hotelCTAProvider.get(), this.destinationCTAProvider.get(), this.storiesTnLProvider.get());
    }
}
