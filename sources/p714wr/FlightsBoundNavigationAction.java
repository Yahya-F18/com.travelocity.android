package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBoundNavigationAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u0019\u0010\r¨\u0006!"}, m122960d2 = {"Lwr/h4;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lwr/h4$a;", "analyticsList", "mipt", "flightsBoundNavigationJcid", "stepIndicatorJcid", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.h4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBoundNavigationAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AnalyticsList> analyticsList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String mipt;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String flightsBoundNavigationJcid;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String stepIndicatorJcid;

    /* compiled from: FlightsBoundNavigationAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/h4$a;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.h4$a, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, analyticsList.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    public FlightsBoundNavigationAction(String str, @NotNull List<AnalyticsList> analyticsList, String str2, @NotNull String flightsBoundNavigationJcid, @NotNull String stepIndicatorJcid) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(flightsBoundNavigationJcid, "flightsBoundNavigationJcid");
        Intrinsics.checkNotNullParameter(stepIndicatorJcid, "stepIndicatorJcid");
        this.accessibility = str;
        this.analyticsList = analyticsList;
        this.mipt = str2;
        this.flightsBoundNavigationJcid = flightsBoundNavigationJcid;
        this.stepIndicatorJcid = stepIndicatorJcid;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<AnalyticsList> m254293b() {
        return this.analyticsList;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFlightsBoundNavigationJcid() {
        return this.flightsBoundNavigationJcid;
    }

    /* renamed from: d, reason: from getter */
    public final String getMipt() {
        return this.mipt;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getStepIndicatorJcid() {
        return this.stepIndicatorJcid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBoundNavigationAction)) {
            return false;
        }
        FlightsBoundNavigationAction flightsBoundNavigationAction = (FlightsBoundNavigationAction) other;
        return Intrinsics.m123810e(this.accessibility, flightsBoundNavigationAction.accessibility) && Intrinsics.m123810e(this.analyticsList, flightsBoundNavigationAction.analyticsList) && Intrinsics.m123810e(this.mipt, flightsBoundNavigationAction.mipt) && Intrinsics.m123810e(this.flightsBoundNavigationJcid, flightsBoundNavigationAction.flightsBoundNavigationJcid) && Intrinsics.m123810e(this.stepIndicatorJcid, flightsBoundNavigationAction.stepIndicatorJcid);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.analyticsList.hashCode()) * 31;
        String str2 = this.mipt;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.flightsBoundNavigationJcid.hashCode()) * 31) + this.stepIndicatorJcid.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsBoundNavigationAction(accessibility=" + this.accessibility + ", analyticsList=" + this.analyticsList + ", mipt=" + this.mipt + ", flightsBoundNavigationJcid=" + this.flightsBoundNavigationJcid + ", stepIndicatorJcid=" + this.stepIndicatorJcid + ")";
    }
}
