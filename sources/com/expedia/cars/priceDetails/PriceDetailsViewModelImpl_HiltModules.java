package com.expedia.cars.priceDetails;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class PriceDetailsViewModelImpl_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(PriceDetailsViewModelImpl priceDetailsViewModelImpl);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private PriceDetailsViewModelImpl_HiltModules() {
    }
}
