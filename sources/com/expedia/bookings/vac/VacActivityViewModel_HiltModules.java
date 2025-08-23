package com.expedia.bookings.vac;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class VacActivityViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(VacActivityViewModel vacActivityViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private VacActivityViewModel_HiltModules() {
    }
}
