package com.expedia.dealdiscovery.presentation.viewmodel;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class DealDestinationViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(DealDestinationViewModel dealDestinationViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private DealDestinationViewModel_HiltModules() {
    }
}
