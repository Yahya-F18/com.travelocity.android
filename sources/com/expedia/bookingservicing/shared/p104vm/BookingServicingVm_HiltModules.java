package com.expedia.bookingservicing.shared.p104vm;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class BookingServicingVm_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(BookingServicingVm bookingServicingVm);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private BookingServicingVm_HiltModules() {
    }
}
