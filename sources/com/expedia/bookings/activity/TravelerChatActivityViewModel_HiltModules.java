package com.expedia.bookings.activity;

import androidx.view.AbstractC4086d1;

/* loaded from: classes3.dex */
public final class TravelerChatActivityViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(TravelerChatActivityViewModel travelerChatActivityViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private TravelerChatActivityViewModel_HiltModules() {
    }
}
