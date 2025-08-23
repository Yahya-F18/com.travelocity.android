package com.expedia.flights.shared.navigation;

import com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsNavigationSourceProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProvider;", "Lcom/expedia/bookings/androidcommon/navigation/NavigationSourceProvider;", "getNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsNavigationSourceProvider extends NavigationSourceProvider {
    @Override // com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider
    @NotNull
    FlightsNavigationSource getNavigationSource();
}
