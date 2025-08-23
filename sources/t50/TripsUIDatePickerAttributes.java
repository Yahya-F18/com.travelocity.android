package t50;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ib0.TripsUIUpdateTripItemDatesPrimer;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIDatePickerAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\"&) By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b \u0010,R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b'\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b*\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b-\u00102R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b.\u0010\u001bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b/\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b0\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010:R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b4\u0010=¨\u0006>"}, m122960d2 = {"Lt50/q1;", "Lma/m0;", "Lt50/q1$a;", "analytics", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", "daysBookableInAdvance", "Lt50/q1$b;", "endDate", "footerText", "itemType", "maxDateRange", "midnightBookingOffset", "minDateRange", "productId", "", "singleDateSelect", "Lt50/q1$c;", "startDate", "Lt50/q1$d;", "updateItemDatesPrimer", "<init>", "(Lt50/q1$a;Ljava/lang/String;ILt50/q1$b;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;ZLt50/q1$c;Lt50/q1$d;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lt50/q1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt50/q1$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lt50/q1$b;", "()Lt50/q1$b;", "h", "i", "j", "k", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "l", "m", "n", "Z", "()Z", "o", "Lt50/q1$c;", "()Lt50/q1$c;", "p", "Lt50/q1$d;", "()Lt50/q1$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.q1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIDatePickerAttributes implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int daysBookableInAdvance;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EndDate endDate;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String footerText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int maxDateRange;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer midnightBookingOffset;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int minDateRange;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String productId;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean singleDateSelect;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final StartDate startDate;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final UpdateItemDatesPrimer updateItemDatesPrimer;

    /* compiled from: TripsUIDatePickerAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/q1$a;", "", "", "__typename", "Lt50/k1;", "tripsUIDatePickerAnalytics", "<init>", "(Ljava/lang/String;Lt50/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/k1;", "()Lt50/k1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.q1$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDatePickerAnalytics tripsUIDatePickerAnalytics;

        public Analytics(@NotNull String __typename, @NotNull TripsUIDatePickerAnalytics tripsUIDatePickerAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDatePickerAnalytics, "tripsUIDatePickerAnalytics");
            this.__typename = __typename;
            this.tripsUIDatePickerAnalytics = tripsUIDatePickerAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDatePickerAnalytics getTripsUIDatePickerAnalytics() {
            return this.tripsUIDatePickerAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.tripsUIDatePickerAnalytics, analytics.tripsUIDatePickerAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDatePickerAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", tripsUIDatePickerAnalytics=" + this.tripsUIDatePickerAnalytics + ")";
        }
    }

    /* compiled from: TripsUIDatePickerAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/q1$b;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.q1$b, reason: from toString */
    public static final /* data */ class EndDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public EndDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof EndDate)) {
                return false;
            }
            EndDate endDate = (EndDate) other;
            return Intrinsics.m123810e(this.__typename, endDate.__typename) && Intrinsics.m123810e(this.date, endDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "EndDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: TripsUIDatePickerAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/q1$c;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.q1$c, reason: from toString */
    public static final /* data */ class StartDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public StartDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof StartDate)) {
                return false;
            }
            StartDate startDate = (StartDate) other;
            return Intrinsics.m123810e(this.__typename, startDate.__typename) && Intrinsics.m123810e(this.date, startDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: TripsUIDatePickerAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/q1$d;", "", "", "__typename", "Lib0/e;", "tripsUIUpdateTripItemDatesPrimer", "<init>", "(Ljava/lang/String;Lib0/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lib0/e;", "()Lib0/e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.q1$d, reason: from toString */
    public static final /* data */ class UpdateItemDatesPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIUpdateTripItemDatesPrimer tripsUIUpdateTripItemDatesPrimer;

        public UpdateItemDatesPrimer(@NotNull String __typename, @NotNull TripsUIUpdateTripItemDatesPrimer tripsUIUpdateTripItemDatesPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIUpdateTripItemDatesPrimer, "tripsUIUpdateTripItemDatesPrimer");
            this.__typename = __typename;
            this.tripsUIUpdateTripItemDatesPrimer = tripsUIUpdateTripItemDatesPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIUpdateTripItemDatesPrimer getTripsUIUpdateTripItemDatesPrimer() {
            return this.tripsUIUpdateTripItemDatesPrimer;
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
            if (!(other instanceof UpdateItemDatesPrimer)) {
                return false;
            }
            UpdateItemDatesPrimer updateItemDatesPrimer = (UpdateItemDatesPrimer) other;
            return Intrinsics.m123810e(this.__typename, updateItemDatesPrimer.__typename) && Intrinsics.m123810e(this.tripsUIUpdateTripItemDatesPrimer, updateItemDatesPrimer.tripsUIUpdateTripItemDatesPrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIUpdateTripItemDatesPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateItemDatesPrimer(__typename=" + this.__typename + ", tripsUIUpdateTripItemDatesPrimer=" + this.tripsUIUpdateTripItemDatesPrimer + ")";
        }
    }

    public TripsUIDatePickerAttributes(@NotNull Analytics analytics, @NotNull String buttonText, int i14, EndDate endDate, String str, @NotNull String itemType, int i15, Integer num, int i16, String str2, boolean z14, StartDate startDate, @NotNull UpdateItemDatesPrimer updateItemDatesPrimer) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(updateItemDatesPrimer, "updateItemDatesPrimer");
        this.analytics = analytics;
        this.buttonText = buttonText;
        this.daysBookableInAdvance = i14;
        this.endDate = endDate;
        this.footerText = str;
        this.itemType = itemType;
        this.maxDateRange = i15;
        this.midnightBookingOffset = num;
        this.minDateRange = i16;
        this.productId = str2;
        this.singleDateSelect = z14;
        this.startDate = startDate;
        this.updateItemDatesPrimer = updateItemDatesPrimer;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: c, reason: from getter */
    public final int getDaysBookableInAdvance() {
        return this.daysBookableInAdvance;
    }

    /* renamed from: d, reason: from getter */
    public final EndDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: e, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIDatePickerAttributes)) {
            return false;
        }
        TripsUIDatePickerAttributes tripsUIDatePickerAttributes = (TripsUIDatePickerAttributes) other;
        return Intrinsics.m123810e(this.analytics, tripsUIDatePickerAttributes.analytics) && Intrinsics.m123810e(this.buttonText, tripsUIDatePickerAttributes.buttonText) && this.daysBookableInAdvance == tripsUIDatePickerAttributes.daysBookableInAdvance && Intrinsics.m123810e(this.endDate, tripsUIDatePickerAttributes.endDate) && Intrinsics.m123810e(this.footerText, tripsUIDatePickerAttributes.footerText) && Intrinsics.m123810e(this.itemType, tripsUIDatePickerAttributes.itemType) && this.maxDateRange == tripsUIDatePickerAttributes.maxDateRange && Intrinsics.m123810e(this.midnightBookingOffset, tripsUIDatePickerAttributes.midnightBookingOffset) && this.minDateRange == tripsUIDatePickerAttributes.minDateRange && Intrinsics.m123810e(this.productId, tripsUIDatePickerAttributes.productId) && this.singleDateSelect == tripsUIDatePickerAttributes.singleDateSelect && Intrinsics.m123810e(this.startDate, tripsUIDatePickerAttributes.startDate) && Intrinsics.m123810e(this.updateItemDatesPrimer, tripsUIDatePickerAttributes.updateItemDatesPrimer);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* renamed from: g, reason: from getter */
    public final int getMaxDateRange() {
        return this.maxDateRange;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getMidnightBookingOffset() {
        return this.midnightBookingOffset;
    }

    public int hashCode() {
        int iHashCode = ((((this.analytics.hashCode() * 31) + this.buttonText.hashCode()) * 31) + Integer.hashCode(this.daysBookableInAdvance)) * 31;
        EndDate endDate = this.endDate;
        int iHashCode2 = (iHashCode + (endDate == null ? 0 : endDate.hashCode())) * 31;
        String str = this.footerText;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.itemType.hashCode()) * 31) + Integer.hashCode(this.maxDateRange)) * 31;
        Integer num = this.midnightBookingOffset;
        int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.minDateRange)) * 31;
        String str2 = this.productId;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.singleDateSelect)) * 31;
        StartDate startDate = this.startDate;
        return ((iHashCode5 + (startDate != null ? startDate.hashCode() : 0)) * 31) + this.updateItemDatesPrimer.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final int getMinDateRange() {
        return this.minDateRange;
    }

    /* renamed from: j, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getSingleDateSelect() {
        return this.singleDateSelect;
    }

    /* renamed from: l, reason: from getter */
    public final StartDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final UpdateItemDatesPrimer getUpdateItemDatesPrimer() {
        return this.updateItemDatesPrimer;
    }

    @NotNull
    public String toString() {
        return "TripsUIDatePickerAttributes(analytics=" + this.analytics + ", buttonText=" + this.buttonText + ", daysBookableInAdvance=" + this.daysBookableInAdvance + ", endDate=" + this.endDate + ", footerText=" + this.footerText + ", itemType=" + this.itemType + ", maxDateRange=" + this.maxDateRange + ", midnightBookingOffset=" + this.midnightBookingOffset + ", minDateRange=" + this.minDateRange + ", productId=" + this.productId + ", singleDateSelect=" + this.singleDateSelect + ", startDate=" + this.startDate + ", updateItemDatesPrimer=" + this.updateItemDatesPrimer + ")";
    }
}
