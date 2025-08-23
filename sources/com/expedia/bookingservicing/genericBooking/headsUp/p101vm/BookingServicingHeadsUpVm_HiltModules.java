package com.expedia.bookingservicing.genericBooking.headsUp.p101vm;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class BookingServicingHeadsUpVm_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(BookingServicingHeadsUpVm bookingServicingHeadsUpVm);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private BookingServicingHeadsUpVm_HiltModules() {
    }
}
