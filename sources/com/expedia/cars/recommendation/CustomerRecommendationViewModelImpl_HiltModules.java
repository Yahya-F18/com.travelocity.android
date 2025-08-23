package com.expedia.cars.recommendation;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class CustomerRecommendationViewModelImpl_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CustomerRecommendationViewModelImpl customerRecommendationViewModelImpl);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CustomerRecommendationViewModelImpl_HiltModules() {
    }
}
