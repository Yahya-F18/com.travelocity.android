package com.expedia.cars.search.sponsoredcontent;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class CarSponsoredContentViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CarSponsoredContentViewModel carSponsoredContentViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CarSponsoredContentViewModel_HiltModules() {
    }
}
