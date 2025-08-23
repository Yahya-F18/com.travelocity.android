package com.expedia.trips.provider;

import androidx.view.AbstractC4086d1;

/* loaded from: classes6.dex */
public final class TripsTemplateLoadingStateProviderViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(TripsTemplateLoadingStateProviderViewModel tripsTemplateLoadingStateProviderViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private TripsTemplateLoadingStateProviderViewModel_HiltModules() {
    }
}
