package com.expedia.flights.searchresults.presentation;

import androidx.view.AbstractC4086d1;

/* loaded from: classes5.dex */
public final class FlightSearchResultsViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(FlightSearchResultsViewModel flightSearchResultsViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private FlightSearchResultsViewModel_HiltModules() {
    }
}
