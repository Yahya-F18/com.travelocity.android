package com.expedia.cars.recommendation;

import com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C13904x859a2410 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C13904x859a2410 INSTANCE = new C13904x859a2410();

        private InstanceHolder() {
        }
    }

    public static C13904x859a2410 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CustomerRecommendationViewModelImpl_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
