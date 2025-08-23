package com.expedia.cars.sortAndFilter;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class CarsSortAndFilterSharedUIViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CarsSortAndFilterSharedUIViewModel_HiltModules() {
    }
}
