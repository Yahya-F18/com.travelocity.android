package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.profile.C17494R;
import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.FlightPreferenceNetworkEvent;
import com.expedia.profile.repo.FlightPreferencesSource;
import com.expedia.profile.typeahead.AirportTypeAheadFragmentViewModel;
import com.expedia.profile.utils.DefaultPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightPreferencesModule.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0005H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0019H\u0007¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/dagger/FlightPreferencesModule;", "", "<init>", "()V", "provideToolbarTitle", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "provideRecyclerViewSpacing", "", "resourcesSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "provideNetworkEvent", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "provideGQLFragmentSource", "Lcom/expedia/profile/personalinfo/GQLFragmentSubmitSource;", "source", "Lcom/expedia/profile/repo/FlightPreferencesSource;", "providePageName", "providePositionProvider", "Lcom/expedia/profile/utils/PositionProvider;", "impl", "Lcom/expedia/profile/utils/DefaultPositionProvider;", "provideTypeAheadFragmentViewModel", "Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragmentViewModel;", "Lcom/expedia/profile/typeahead/AirportTypeAheadFragmentViewModel;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightPreferencesModule {
    public static final int $stable = 0;

    @NotNull
    public final GQLFragmentSubmitSource provideGQLFragmentSource(@NotNull FlightPreferencesSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source;
    }

    @NotNull
    public final SystemEvent provideNetworkEvent() {
        return FlightPreferenceNetworkEvent.INSTANCE;
    }

    @NotNull
    public final String providePageName() {
        return "App.Account.FlightPreference";
    }

    @NotNull
    public final PositionProvider providePositionProvider(@NotNull DefaultPositionProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    public final int provideRecyclerViewSpacing(@NotNull IFetchResources resourcesSource) {
        Intrinsics.checkNotNullParameter(resourcesSource, "resourcesSource");
        return resourcesSource.dimenPixelSize(C18515R.dimen.spacing__3x);
    }

    @NotNull
    public final String provideToolbarTitle(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return stringSource.fetch(C17494R.string.flight_preferences_activity_toolbar_title);
    }

    @NotNull
    public final TypeAheadFragmentViewModel provideTypeAheadFragmentViewModel(@NotNull AirportTypeAheadFragmentViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
