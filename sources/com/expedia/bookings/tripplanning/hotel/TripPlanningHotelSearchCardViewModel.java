package com.expedia.bookings.tripplanning.hotel;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel;
import com.expedia.hotels.deeplink.HotelExtras;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningHotelSearchCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÂ\u0003J\t\u0010 \u001a\u00020\nHÂ\u0003J;\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/hotel/TripPlanningHotelSearchCardViewModel;", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "title", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "contentDescription", "", "launcher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelSearchCardTracking", "Lcom/expedia/bookings/tripplanning/hotel/HotelSearchCardTracking;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/tripplanning/hotel/HotelSearchCardTracking;)V", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "getContentDescription", "()Ljava/lang/String;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "setHotelSearchParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningHotelSearchCardViewModel implements TripPlanningSearchCardViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final HotelSearchCardTracking hotelSearchCardTracking;
    public HotelSearchParams hotelSearchParams;

    @NotNull
    private final HotelLauncher launcher;

    @NotNull
    private final CharSequence subtitle;

    @NotNull
    private final CharSequence title;

    public TripPlanningHotelSearchCardViewModel(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull String contentDescription, @NotNull HotelLauncher launcher, @NotNull HotelSearchCardTracking hotelSearchCardTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(hotelSearchCardTracking, "hotelSearchCardTracking");
        this.title = title;
        this.subtitle = subtitle;
        this.contentDescription = contentDescription;
        this.launcher = launcher;
        this.hotelSearchCardTracking = hotelSearchCardTracking;
    }

    /* renamed from: component4, reason: from getter */
    private final HotelLauncher getLauncher() {
        return this.launcher;
    }

    /* renamed from: component5, reason: from getter */
    private final HotelSearchCardTracking getHotelSearchCardTracking() {
        return this.hotelSearchCardTracking;
    }

    public static /* synthetic */ TripPlanningHotelSearchCardViewModel copy$default(TripPlanningHotelSearchCardViewModel tripPlanningHotelSearchCardViewModel, CharSequence charSequence, CharSequence charSequence2, String str, HotelLauncher hotelLauncher, HotelSearchCardTracking hotelSearchCardTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripPlanningHotelSearchCardViewModel.title;
        }
        if ((i14 & 2) != 0) {
            charSequence2 = tripPlanningHotelSearchCardViewModel.subtitle;
        }
        if ((i14 & 4) != 0) {
            str = tripPlanningHotelSearchCardViewModel.contentDescription;
        }
        if ((i14 & 8) != 0) {
            hotelLauncher = tripPlanningHotelSearchCardViewModel.launcher;
        }
        if ((i14 & 16) != 0) {
            hotelSearchCardTracking = tripPlanningHotelSearchCardViewModel.hotelSearchCardTracking;
        }
        HotelSearchCardTracking hotelSearchCardTracking2 = hotelSearchCardTracking;
        String str2 = str;
        return tripPlanningHotelSearchCardViewModel.copy(charSequence, charSequence2, str2, hotelLauncher, hotelSearchCardTracking2);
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
    public final TripPlanningHotelSearchCardViewModel copy(@NotNull CharSequence title, @NotNull CharSequence subtitle, @NotNull String contentDescription, @NotNull HotelLauncher launcher, @NotNull HotelSearchCardTracking hotelSearchCardTracking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(hotelSearchCardTracking, "hotelSearchCardTracking");
        return new TripPlanningHotelSearchCardViewModel(title, subtitle, contentDescription, launcher, hotelSearchCardTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningHotelSearchCardViewModel)) {
            return false;
        }
        TripPlanningHotelSearchCardViewModel tripPlanningHotelSearchCardViewModel = (TripPlanningHotelSearchCardViewModel) other;
        return Intrinsics.m123810e(this.title, tripPlanningHotelSearchCardViewModel.title) && Intrinsics.m123810e(this.subtitle, tripPlanningHotelSearchCardViewModel.subtitle) && Intrinsics.m123810e(this.contentDescription, tripPlanningHotelSearchCardViewModel.contentDescription) && Intrinsics.m123810e(this.launcher, tripPlanningHotelSearchCardViewModel.launcher) && Intrinsics.m123810e(this.hotelSearchCardTracking, tripPlanningHotelSearchCardViewModel.hotelSearchCardTracking);
    }

    @Override // com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel
    @NotNull
    public String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final HotelSearchParams getHotelSearchParams() {
        HotelSearchParams hotelSearchParams = this.hotelSearchParams;
        if (hotelSearchParams != null) {
            return hotelSearchParams;
        }
        Intrinsics.m123828w(HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS);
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
        return (((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.launcher.hashCode()) * 31) + this.hotelSearchCardTracking.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        this.hotelSearchCardTracking.trackHotelSearchCardClicked();
        HotelLauncher hotelLauncher = this.launcher;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hotelLauncher.startHotelSearch(context, getHotelSearchParams());
    }

    public final void setHotelSearchParams(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<set-?>");
        this.hotelSearchParams = hotelSearchParams;
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.subtitle;
        return "TripPlanningHotelSearchCardViewModel(title=" + ((Object) charSequence) + ", subtitle=" + ((Object) charSequence2) + ", contentDescription=" + this.contentDescription + ", launcher=" + this.launcher + ", hotelSearchCardTracking=" + this.hotelSearchCardTracking + ")";
    }
}
