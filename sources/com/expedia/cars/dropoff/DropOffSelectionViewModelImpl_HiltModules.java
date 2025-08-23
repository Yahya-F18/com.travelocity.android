package com.expedia.cars.dropoff;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class DropOffSelectionViewModelImpl_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private DropOffSelectionViewModelImpl_HiltModules() {
    }
}
