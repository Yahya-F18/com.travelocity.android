package com.expedia.bookings.launch.trip;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelLaunchViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0016J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÂ\u0003J\t\u0010\u001e\u001a\u00020\tHÂ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÂ\u0003J\t\u0010 \u001a\u00020\rHÂ\u0003JU\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/HotelLaunchViewModel;", "Lcom/expedia/bookings/launch/trip/TripLaunchViewModel;", "title", "", "subtitle1", "subtitle2", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "tracking", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "navEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "model", "Lcom/expedia/bookings/launch/trip/TripCardModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/launch/trip/TripCardModel;)V", "sortedLobs", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "getSortedLobs", "()Ljava/util/List;", "setHotelName", "", "setHotelDateRange", "setHotelCheckInOrOutTime", "handleClick", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelLaunchViewModel extends TripLaunchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final TripCardModel model;

    @NotNull
    private final TripsNavigationEventProducer navEventProducer;

    @NotNull
    private final List<TripFolderLOB> sortedLobs;
    private final String subtitle1;
    private final String subtitle2;
    private final String title;

    @NotNull
    private final AnalyticsLogger tracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelLaunchViewModel(String str, String str2, String str3, @NotNull SDUIAnalytics analytics, @NotNull AnalyticsLogger tracking, @NotNull TripsNavigationEventProducer navEventProducer, @NotNull TripCardModel model) {
        super(model);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        Intrinsics.checkNotNullParameter(model, "model");
        this.title = str;
        this.subtitle1 = str2;
        this.subtitle2 = str3;
        this.analytics = analytics;
        this.tracking = tracking;
        this.navEventProducer = navEventProducer;
        this.model = model;
        this.sortedLobs = C41062e.m123518e(TripFolderLOB.HOTEL);
        setHotelName();
        setHotelDateRange();
        setHotelCheckInOrOutTime();
    }

    /* renamed from: component1, reason: from getter */
    private final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    private final String getSubtitle1() {
        return this.subtitle1;
    }

    /* renamed from: component3, reason: from getter */
    private final String getSubtitle2() {
        return this.subtitle2;
    }

    /* renamed from: component4, reason: from getter */
    private final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component5, reason: from getter */
    private final AnalyticsLogger getTracking() {
        return this.tracking;
    }

    /* renamed from: component6, reason: from getter */
    private final TripsNavigationEventProducer getNavEventProducer() {
        return this.navEventProducer;
    }

    /* renamed from: component7, reason: from getter */
    private final TripCardModel getModel() {
        return this.model;
    }

    public static /* synthetic */ HotelLaunchViewModel copy$default(HotelLaunchViewModel hotelLaunchViewModel, String str, String str2, String str3, SDUIAnalytics sDUIAnalytics, AnalyticsLogger analyticsLogger, TripsNavigationEventProducer tripsNavigationEventProducer, TripCardModel tripCardModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelLaunchViewModel.title;
        }
        if ((i14 & 2) != 0) {
            str2 = hotelLaunchViewModel.subtitle1;
        }
        if ((i14 & 4) != 0) {
            str3 = hotelLaunchViewModel.subtitle2;
        }
        if ((i14 & 8) != 0) {
            sDUIAnalytics = hotelLaunchViewModel.analytics;
        }
        if ((i14 & 16) != 0) {
            analyticsLogger = hotelLaunchViewModel.tracking;
        }
        if ((i14 & 32) != 0) {
            tripsNavigationEventProducer = hotelLaunchViewModel.navEventProducer;
        }
        if ((i14 & 64) != 0) {
            tripCardModel = hotelLaunchViewModel.model;
        }
        TripsNavigationEventProducer tripsNavigationEventProducer2 = tripsNavigationEventProducer;
        TripCardModel tripCardModel2 = tripCardModel;
        AnalyticsLogger analyticsLogger2 = analyticsLogger;
        String str4 = str3;
        return hotelLaunchViewModel.copy(str, str2, str4, sDUIAnalytics, analyticsLogger2, tripsNavigationEventProducer2, tripCardModel2);
    }

    private final void setHotelCheckInOrOutTime() {
        if (this.subtitle2 != null) {
            getSecondSubtitleSubject().onNext(this.subtitle2);
        }
    }

    private final void setHotelDateRange() {
        if (this.subtitle1 != null) {
            getSubtitleSubject().onNext(this.subtitle1);
            getSubtitleContDescSubject().onNext(this.subtitle1);
        }
    }

    private final void setHotelName() {
        if (this.title != null) {
            getTitleSubject().onNext(this.title);
        }
    }

    @NotNull
    public final HotelLaunchViewModel copy(String title, String subtitle1, String subtitle2, @NotNull SDUIAnalytics analytics, @NotNull AnalyticsLogger tracking, @NotNull TripsNavigationEventProducer navEventProducer, @NotNull TripCardModel model) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        Intrinsics.checkNotNullParameter(model, "model");
        return new HotelLaunchViewModel(title, subtitle1, subtitle2, analytics, tracking, navEventProducer, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelLaunchViewModel)) {
            return false;
        }
        HotelLaunchViewModel hotelLaunchViewModel = (HotelLaunchViewModel) other;
        return Intrinsics.m123810e(this.title, hotelLaunchViewModel.title) && Intrinsics.m123810e(this.subtitle1, hotelLaunchViewModel.subtitle1) && Intrinsics.m123810e(this.subtitle2, hotelLaunchViewModel.subtitle2) && Intrinsics.m123810e(this.analytics, hotelLaunchViewModel.analytics) && Intrinsics.m123810e(this.tracking, hotelLaunchViewModel.tracking) && Intrinsics.m123810e(this.navEventProducer, hotelLaunchViewModel.navEventProducer) && Intrinsics.m123810e(this.model, hotelLaunchViewModel.model);
    }

    @Override // com.expedia.bookings.launch.trip.TripLaunchViewModel
    @NotNull
    public List<TripFolderLOB> getSortedLobs() {
        return this.sortedLobs;
    }

    @Override // com.expedia.bookings.launch.trip.TripLaunchViewModel
    public void handleClick() {
        AnalyticsLogger.DefaultImpls.logEvent$default(this.tracking, this.analytics, null, 2, null);
        this.navEventProducer.launchTripOverview(this.model.getFolderId());
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle1;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle2;
        return ((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.analytics.hashCode()) * 31) + this.tracking.hashCode()) * 31) + this.navEventProducer.hashCode()) * 31) + this.model.hashCode();
    }

    @NotNull
    public String toString() {
        return "HotelLaunchViewModel(title=" + this.title + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", analytics=" + this.analytics + ", tracking=" + this.tracking + ", navEventProducer=" + this.navEventProducer + ", model=" + this.model + ")";
    }
}
