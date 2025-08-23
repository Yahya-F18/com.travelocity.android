package com.expedia.cars.shared;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class CarResultsActivityViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CarResultsActivityViewModel carResultsActivityViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CarResultsActivityViewModel_HiltModules() {
    }
}
