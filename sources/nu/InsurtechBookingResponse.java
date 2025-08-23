package nu;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.jt1;
import md0.yr1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechBookingResponse.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001b$(\u001d\u0019B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lnu/j;", "Lma/m0;", "Lnu/j$b;", "bookingDetails", "", GrowthMobileProviderImpl.MESSAGE, "Lmd0/jt1;", "status", "", "Lnu/j$c;", "errors", "Lnu/j$a;", "analytics", "<init>", "(Lnu/j$b;Ljava/lang/String;Lmd0/jt1;Ljava/util/List;Lnu/j$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnu/j$b;", "b", "()Lnu/j$b;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/jt1;", "()Lmd0/jt1;", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "h", "Lnu/j$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnu/j$a;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.j, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechBookingResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final BookingDetails bookingDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String message;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final jt1 status;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Error> errors;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* compiled from: InsurtechBookingResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/j$a;", "", "", "__typename", "Lnu/j$d;", "onInsurtechAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/j$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/j$d;", "()Lnu/j$d;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.j$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnInsurtechAnalyticsData onInsurtechAnalyticsData;

        public Analytics(@NotNull String __typename, @NotNull OnInsurtechAnalyticsData onInsurtechAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onInsurtechAnalyticsData, "onInsurtechAnalyticsData");
            this.__typename = __typename;
            this.onInsurtechAnalyticsData = onInsurtechAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnInsurtechAnalyticsData getOnInsurtechAnalyticsData() {
            return this.onInsurtechAnalyticsData;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.onInsurtechAnalyticsData, analytics.onInsurtechAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onInsurtechAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", onInsurtechAnalyticsData=" + this.onInsurtechAnalyticsData + ")";
        }
    }

    /* compiled from: InsurtechBookingResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lnu/j$b;", "", "", "tripId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.j$b, reason: from toString */
    public static final /* data */ class BookingDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String tripId;

        public BookingDetails(String str) {
            this.tripId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getTripId() {
            return this.tripId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BookingDetails) && Intrinsics.m123810e(this.tripId, ((BookingDetails) other).tripId);
        }

        public int hashCode() {
            String str = this.tripId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingDetails(tripId=" + this.tripId + ")";
        }
    }

    /* compiled from: InsurtechBookingResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/j$c;", "", "", "__typename", "Lnu/j$e;", "onInsurtechBookingError", "<init>", "(Ljava/lang/String;Lnu/j$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/j$e;", "()Lnu/j$e;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.j$c, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnInsurtechBookingError onInsurtechBookingError;

        public Error(@NotNull String __typename, @NotNull OnInsurtechBookingError onInsurtechBookingError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onInsurtechBookingError, "onInsurtechBookingError");
            this.__typename = __typename;
            this.onInsurtechBookingError = onInsurtechBookingError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnInsurtechBookingError getOnInsurtechBookingError() {
            return this.onInsurtechBookingError;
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
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.__typename, error.__typename) && Intrinsics.m123810e(this.onInsurtechBookingError, error.onInsurtechBookingError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onInsurtechBookingError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(__typename=" + this.__typename + ", onInsurtechBookingError=" + this.onInsurtechBookingError + ")";
        }
    }

    /* compiled from: InsurtechBookingResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/j$d;", "", "", "__typename", "Lnu/q;", "insurtechClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lnu/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/q;", "()Lnu/q;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.j$d, reason: from toString */
    public static final /* data */ class OnInsurtechAnalyticsData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechClickstreamAnalytics insurtechClickstreamAnalytics;

        public OnInsurtechAnalyticsData(@NotNull String __typename, InsurtechClickstreamAnalytics insurtechClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechClickstreamAnalytics = insurtechClickstreamAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalytics getInsurtechClickstreamAnalytics() {
            return this.insurtechClickstreamAnalytics;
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
            if (!(other instanceof OnInsurtechAnalyticsData)) {
                return false;
            }
            OnInsurtechAnalyticsData onInsurtechAnalyticsData = (OnInsurtechAnalyticsData) other;
            return Intrinsics.m123810e(this.__typename, onInsurtechAnalyticsData.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalytics, onInsurtechAnalyticsData.insurtechClickstreamAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechClickstreamAnalytics insurtechClickstreamAnalytics = this.insurtechClickstreamAnalytics;
            return iHashCode + (insurtechClickstreamAnalytics == null ? 0 : insurtechClickstreamAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnInsurtechAnalyticsData(__typename=" + this.__typename + ", insurtechClickstreamAnalytics=" + this.insurtechClickstreamAnalytics + ")";
        }
    }

    /* compiled from: InsurtechBookingResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/j$e;", "", "", GrowthMobileProviderImpl.MESSAGE, "Lmd0/yr1;", "type", "<init>", "(Ljava/lang/String;Lmd0/yr1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/yr1;", "()Lmd0/yr1;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.j$e, reason: from toString */
    public static final /* data */ class OnInsurtechBookingError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String message;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final yr1 type;

        public OnInsurtechBookingError(String str, yr1 yr1Var) {
            this.message = str;
            this.type = yr1Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: b, reason: from getter */
        public final yr1 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnInsurtechBookingError)) {
                return false;
            }
            OnInsurtechBookingError onInsurtechBookingError = (OnInsurtechBookingError) other;
            return Intrinsics.m123810e(this.message, onInsurtechBookingError.message) && this.type == onInsurtechBookingError.type;
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            yr1 yr1Var = this.type;
            return iHashCode + (yr1Var != null ? yr1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnInsurtechBookingError(message=" + this.message + ", type=" + this.type + ")";
        }
    }

    public InsurtechBookingResponse(BookingDetails bookingDetails, String str, jt1 jt1Var, List<Error> list, Analytics analytics) {
        this.bookingDetails = bookingDetails;
        this.message = str;
        this.status = jt1Var;
        this.errors = list;
        this.analytics = analytics;
    }

    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final BookingDetails getBookingDetails() {
        return this.bookingDetails;
    }

    /* renamed from: c */
    public final List<Error> m175020c() {
        return this.errors;
    }

    /* renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: e, reason: from getter */
    public final jt1 getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechBookingResponse)) {
            return false;
        }
        InsurtechBookingResponse insurtechBookingResponse = (InsurtechBookingResponse) other;
        return Intrinsics.m123810e(this.bookingDetails, insurtechBookingResponse.bookingDetails) && Intrinsics.m123810e(this.message, insurtechBookingResponse.message) && this.status == insurtechBookingResponse.status && Intrinsics.m123810e(this.errors, insurtechBookingResponse.errors) && Intrinsics.m123810e(this.analytics, insurtechBookingResponse.analytics);
    }

    public int hashCode() {
        BookingDetails bookingDetails = this.bookingDetails;
        int iHashCode = (bookingDetails == null ? 0 : bookingDetails.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        jt1 jt1Var = this.status;
        int iHashCode3 = (iHashCode2 + (jt1Var == null ? 0 : jt1Var.hashCode())) * 31;
        List<Error> list = this.errors;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Analytics analytics = this.analytics;
        return iHashCode4 + (analytics != null ? analytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechBookingResponse(bookingDetails=" + this.bookingDetails + ", message=" + this.message + ", status=" + this.status + ", errors=" + this.errors + ", analytics=" + this.analytics + ")";
    }
}
