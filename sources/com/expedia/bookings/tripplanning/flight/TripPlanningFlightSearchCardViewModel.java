package com.expedia.bookings.tripplanning.flight;

import android.view.View;
import com.expedia.bookings.navigation.FlightLauncher;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel;
import com.expedia.flights.search.params.FlightSearchParams;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFlightSearchCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÂ\u0003J\t\u0010 \u001a\u00020\nHÂ\u0003J;\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSearchCardViewModel;", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "title", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "contentDescription", "", "launcher", "Lcom/expedia/bookings/navigation/FlightLauncher;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/expedia/bookings/navigation/FlightLauncher;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getContentDescription", "()Ljava/lang/String;", "searchParams", "Lcom/expedia/flights/search/params/FlightSearchParams;", "getSearchParams", "()Lcom/expedia/flights/search/params/FlightSearchParams;", "setSearchParams", "(Lcom/expedia/flights/search/params/FlightSearchParams;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningFlightSearchCardViewModel implements TripPlanningSearchCardViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final FlightLauncher launcher;
    public FlightSearchParams searchParams;

    @NotNull
    private final CharSequence subtitle;

    @NotNull
    private final CharSequence title;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningFlightSearchCardViewModel(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull String contentDescription, @NotNull FlightLauncher launcher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.title = title;
        this.subtitle = subtitle;
        this.contentDescription = contentDescription;
        this.launcher = launcher;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
    }

    /* renamed from: component4, reason: from getter */
    private final FlightLauncher getLauncher() {
        return this.launcher;
    }

    /* renamed from: component5, reason: from getter */
    private final TripPlanningFoldersTracking getTripPlanningFoldersTracking() {
        return this.tripPlanningFoldersTracking;
    }

    public static /* synthetic */ TripPlanningFlightSearchCardViewModel copy$default(TripPlanningFlightSearchCardViewModel tripPlanningFlightSearchCardViewModel, CharSequence charSequence, CharSequence charSequence2, String str, FlightLauncher flightLauncher, TripPlanningFoldersTracking tripPlanningFoldersTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripPlanningFlightSearchCardViewModel.title;
        }
        if ((i14 & 2) != 0) {
            charSequence2 = tripPlanningFlightSearchCardViewModel.subtitle;
        }
        if ((i14 & 4) != 0) {
            str = tripPlanningFlightSearchCardViewModel.contentDescription;
        }
        if ((i14 & 8) != 0) {
            flightLauncher = tripPlanningFlightSearchCardViewModel.launcher;
        }
        if ((i14 & 16) != 0) {
            tripPlanningFoldersTracking = tripPlanningFlightSearchCardViewModel.tripPlanningFoldersTracking;
        }
        TripPlanningFoldersTracking tripPlanningFoldersTracking2 = tripPlanningFoldersTracking;
        String str2 = str;
        return tripPlanningFlightSearchCardViewModel.copy(charSequence, charSequence2, str2, flightLauncher, tripPlanningFoldersTracking2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final TripPlanningFlightSearchCardViewModel copy(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull String contentDescription, @NotNull FlightLauncher launcher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        return new TripPlanningFlightSearchCardViewModel(title, subtitle, contentDescription, launcher, tripPlanningFoldersTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningFlightSearchCardViewModel)) {
            return false;
        }
        TripPlanningFlightSearchCardViewModel tripPlanningFlightSearchCardViewModel = (TripPlanningFlightSearchCardViewModel) other;
        return Intrinsics.m123810e(this.title, tripPlanningFlightSearchCardViewModel.title) && Intrinsics.m123810e(this.subtitle, tripPlanningFlightSearchCardViewModel.subtitle) && Intrinsics.m123810e(this.contentDescription, tripPlanningFlightSearchCardViewModel.contentDescription) && Intrinsics.m123810e(this.launcher, tripPlanningFlightSearchCardViewModel.launcher) && Intrinsics.m123810e(this.tripPlanningFoldersTracking, tripPlanningFlightSearchCardViewModel.tripPlanningFoldersTracking);
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final FlightSearchParams getSearchParams() {
        FlightSearchParams flightSearchParams = this.searchParams;
        if (flightSearchParams != null) {
            return flightSearchParams;
        }
        Intrinsics.m123828w("searchParams");
        return null;
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public CharSequence getSubtitle() {
        return this.subtitle;
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public CharSequence getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.launcher.hashCode()) * 31) + this.tripPlanningFoldersTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.launcher.startFlightSearch(getSearchParams());
        this.tripPlanningFoldersTracking.trackFlightSearchCardClicked();
    }

    public final void setSearchParams(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<set-?>");
        this.searchParams = flightSearchParams;
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.subtitle;
        return "TripPlanningFlightSearchCardViewModel(title=" + ((Object) charSequence) + ", subtitle=" + ((Object) charSequence2) + ", contentDescription=" + this.contentDescription + ", launcher=" + this.launcher + ", tripPlanningFoldersTracking=" + this.tripPlanningFoldersTracking + ")";
    }
}
