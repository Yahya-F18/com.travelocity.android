package com.expedia.cars.search;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class CarSearchResultsViewModelImpl_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CarSearchResultsViewModelImpl_HiltModules() {
    }
}
