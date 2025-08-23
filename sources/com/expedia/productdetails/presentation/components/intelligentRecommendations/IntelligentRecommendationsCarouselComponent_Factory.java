package com.expedia.productdetails.presentation.components.intelligentRecommendations;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class IntelligentRecommendationsCarouselComponent_Factory implements InterfaceC86007c<IntelligentRecommendationsCarouselComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public IntelligentRecommendationsCarouselComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static IntelligentRecommendationsCarouselComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new IntelligentRecommendationsCarouselComponent_Factory(interfaceC83974a);
    }

    public static IntelligentRecommendationsCarouselComponent newInstance(TnLEvaluator tnLEvaluator) {
        return new IntelligentRecommendationsCarouselComponent(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public IntelligentRecommendationsCarouselComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
