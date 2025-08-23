package com.expedia.bookings.vac;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class TripCollaborationActivityViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(TripCollaborationActivityViewModel tripCollaborationActivityViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private TripCollaborationActivityViewModel_HiltModules() {
    }
}
