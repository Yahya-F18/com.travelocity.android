package t50;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIDateSelectorAttributes.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001:\u0005%\"58>B\u0085\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u001dR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b.\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b1\u00103R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b%\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010#\u001a\u0004\b8\u0010\u001bR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b\"\u0010;R \u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010A\u001a\u0004\b>\u0010?R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b7\u0010D¨\u0006E"}, m122960d2 = {"Lt50/a2;", "Lma/m0;", "", "startDateInputLabel", "endDateInputLabel", "Lt50/a2$e;", "startDate", "Lt50/a2$d;", "endDate", C20314k.a.f69542n, "", "minDateRange", "maxDateRange", "midnightBookingOffset", "daysBookableInAdvance", "Lt50/a2$b;", "bottomContainer", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lt50/a2$c;", "clickstreamAnalytics", "Lt50/a2$a;", "analytics", "", "isSingleDateSelection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lt50/a2$e;Lt50/a2$d;Ljava/lang/String;IILjava/lang/Integer;ILt50/a2$b;Ljava/lang/String;Lt50/a2$c;Lt50/a2$a;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "m", "e", "g", PhoneLaunchActivity.TAG, "Lt50/a2$e;", "l", "()Lt50/a2$e;", "Lt50/a2$d;", "()Lt50/a2$d;", "h", "i", "I", "k", "j", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lt50/a2$b;", "b", "()Lt50/a2$b;", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "Lt50/a2$c;", "()Lt50/a2$c;", "p", "Lt50/a2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt50/a2$a;", "getAnalytics$annotations", "()V", "q", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.a2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIDateSelectorAttributes implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String startDateInputLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String endDateInputLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final StartDate startDate;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EndDate endDate;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String locale;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int minDateRange;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int maxDateRange;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer midnightBookingOffset;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int daysBookableInAdvance;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final BottomContainer bottomContainer;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonText;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final Boolean isSingleDateSelection;

    /* compiled from: TripsUIDateSelectorAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/a2$a;", "", "", "__typename", "Lt50/w1;", "tripsUIDateSelectorAnalytics", "<init>", "(Ljava/lang/String;Lt50/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/w1;", "()Lt50/w1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.a2$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDateSelectorAnalytics tripsUIDateSelectorAnalytics;

        public Analytics(@NotNull String __typename, @NotNull TripsUIDateSelectorAnalytics tripsUIDateSelectorAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDateSelectorAnalytics, "tripsUIDateSelectorAnalytics");
            this.__typename = __typename;
            this.tripsUIDateSelectorAnalytics = tripsUIDateSelectorAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDateSelectorAnalytics getTripsUIDateSelectorAnalytics() {
            return this.tripsUIDateSelectorAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.tripsUIDateSelectorAnalytics, analytics.tripsUIDateSelectorAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDateSelectorAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", tripsUIDateSelectorAnalytics=" + this.tripsUIDateSelectorAnalytics + ")";
        }
    }

    /* compiled from: TripsUIDateSelectorAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/a2$b;", "", "", "__typename", "Lt50/h2;", "tripsUIDateSelectorBottomContainer", "<init>", "(Ljava/lang/String;Lt50/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/h2;", "()Lt50/h2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.a2$b, reason: from toString */
    public static final /* data */ class BottomContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDateSelectorBottomContainer tripsUIDateSelectorBottomContainer;

        public BottomContainer(@NotNull String __typename, @NotNull TripsUIDateSelectorBottomContainer tripsUIDateSelectorBottomContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDateSelectorBottomContainer, "tripsUIDateSelectorBottomContainer");
            this.__typename = __typename;
            this.tripsUIDateSelectorBottomContainer = tripsUIDateSelectorBottomContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDateSelectorBottomContainer getTripsUIDateSelectorBottomContainer() {
            return this.tripsUIDateSelectorBottomContainer;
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
            if (!(other instanceof BottomContainer)) {
                return false;
            }
            BottomContainer bottomContainer = (BottomContainer) other;
            return Intrinsics.m123810e(this.__typename, bottomContainer.__typename) && Intrinsics.m123810e(this.tripsUIDateSelectorBottomContainer, bottomContainer.tripsUIDateSelectorBottomContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDateSelectorBottomContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "BottomContainer(__typename=" + this.__typename + ", tripsUIDateSelectorBottomContainer=" + this.tripsUIDateSelectorBottomContainer + ")";
        }
    }

    /* compiled from: TripsUIDateSelectorAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/a2$c;", "", "", "__typename", "Lt50/n;", "tripsDateSelectorClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lt50/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/n;", "()Lt50/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.a2$c, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsDateSelectorClickstreamAnalytics tripsDateSelectorClickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull TripsDateSelectorClickstreamAnalytics tripsDateSelectorClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsDateSelectorClickstreamAnalytics, "tripsDateSelectorClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsDateSelectorClickstreamAnalytics = tripsDateSelectorClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsDateSelectorClickstreamAnalytics getTripsDateSelectorClickstreamAnalytics() {
            return this.tripsDateSelectorClickstreamAnalytics;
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
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.tripsDateSelectorClickstreamAnalytics, clickstreamAnalytics.tripsDateSelectorClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsDateSelectorClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", tripsDateSelectorClickstreamAnalytics=" + this.tripsDateSelectorClickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsUIDateSelectorAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/a2$d;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.a2$d, reason: from toString */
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

    /* compiled from: TripsUIDateSelectorAttributes.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt50/a2$e;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t50.a2$e, reason: from toString */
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

    public TripsUIDateSelectorAttributes(String str, String str2, StartDate startDate, EndDate endDate, @NotNull String locale, int i14, int i15, Integer num, int i16, BottomContainer bottomContainer, @NotNull String buttonText, @NotNull ClickstreamAnalytics clickstreamAnalytics, @NotNull Analytics analytics, Boolean bool) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.startDateInputLabel = str;
        this.endDateInputLabel = str2;
        this.startDate = startDate;
        this.endDate = endDate;
        this.locale = locale;
        this.minDateRange = i14;
        this.maxDateRange = i15;
        this.midnightBookingOffset = num;
        this.daysBookableInAdvance = i16;
        this.bottomContainer = bottomContainer;
        this.buttonText = buttonText;
        this.clickstreamAnalytics = clickstreamAnalytics;
        this.analytics = analytics;
        this.isSingleDateSelection = bool;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final BottomContainer getBottomContainer() {
        return this.bottomContainer;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final int getDaysBookableInAdvance() {
        return this.daysBookableInAdvance;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIDateSelectorAttributes)) {
            return false;
        }
        TripsUIDateSelectorAttributes tripsUIDateSelectorAttributes = (TripsUIDateSelectorAttributes) other;
        return Intrinsics.m123810e(this.startDateInputLabel, tripsUIDateSelectorAttributes.startDateInputLabel) && Intrinsics.m123810e(this.endDateInputLabel, tripsUIDateSelectorAttributes.endDateInputLabel) && Intrinsics.m123810e(this.startDate, tripsUIDateSelectorAttributes.startDate) && Intrinsics.m123810e(this.endDate, tripsUIDateSelectorAttributes.endDate) && Intrinsics.m123810e(this.locale, tripsUIDateSelectorAttributes.locale) && this.minDateRange == tripsUIDateSelectorAttributes.minDateRange && this.maxDateRange == tripsUIDateSelectorAttributes.maxDateRange && Intrinsics.m123810e(this.midnightBookingOffset, tripsUIDateSelectorAttributes.midnightBookingOffset) && this.daysBookableInAdvance == tripsUIDateSelectorAttributes.daysBookableInAdvance && Intrinsics.m123810e(this.bottomContainer, tripsUIDateSelectorAttributes.bottomContainer) && Intrinsics.m123810e(this.buttonText, tripsUIDateSelectorAttributes.buttonText) && Intrinsics.m123810e(this.clickstreamAnalytics, tripsUIDateSelectorAttributes.clickstreamAnalytics) && Intrinsics.m123810e(this.analytics, tripsUIDateSelectorAttributes.analytics) && Intrinsics.m123810e(this.isSingleDateSelection, tripsUIDateSelectorAttributes.isSingleDateSelection);
    }

    /* renamed from: f, reason: from getter */
    public final EndDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: g, reason: from getter */
    public final String getEndDateInputLabel() {
        return this.endDateInputLabel;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    public int hashCode() {
        String str = this.startDateInputLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endDateInputLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        StartDate startDate = this.startDate;
        int iHashCode3 = (iHashCode2 + (startDate == null ? 0 : startDate.hashCode())) * 31;
        EndDate endDate = this.endDate;
        int iHashCode4 = (((((((iHashCode3 + (endDate == null ? 0 : endDate.hashCode())) * 31) + this.locale.hashCode()) * 31) + Integer.hashCode(this.minDateRange)) * 31) + Integer.hashCode(this.maxDateRange)) * 31;
        Integer num = this.midnightBookingOffset;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.daysBookableInAdvance)) * 31;
        BottomContainer bottomContainer = this.bottomContainer;
        int iHashCode6 = (((((((iHashCode5 + (bottomContainer == null ? 0 : bottomContainer.hashCode())) * 31) + this.buttonText.hashCode()) * 31) + this.clickstreamAnalytics.hashCode()) * 31) + this.analytics.hashCode()) * 31;
        Boolean bool = this.isSingleDateSelection;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getMaxDateRange() {
        return this.maxDateRange;
    }

    /* renamed from: j, reason: from getter */
    public final Integer getMidnightBookingOffset() {
        return this.midnightBookingOffset;
    }

    /* renamed from: k, reason: from getter */
    public final int getMinDateRange() {
        return this.minDateRange;
    }

    /* renamed from: l, reason: from getter */
    public final StartDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: m, reason: from getter */
    public final String getStartDateInputLabel() {
        return this.startDateInputLabel;
    }

    /* renamed from: n, reason: from getter */
    public final Boolean getIsSingleDateSelection() {
        return this.isSingleDateSelection;
    }

    @NotNull
    public String toString() {
        return "TripsUIDateSelectorAttributes(startDateInputLabel=" + this.startDateInputLabel + ", endDateInputLabel=" + this.endDateInputLabel + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", locale=" + this.locale + ", minDateRange=" + this.minDateRange + ", maxDateRange=" + this.maxDateRange + ", midnightBookingOffset=" + this.midnightBookingOffset + ", daysBookableInAdvance=" + this.daysBookableInAdvance + ", bottomContainer=" + this.bottomContainer + ", buttonText=" + this.buttonText + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ", analytics=" + this.analytics + ", isSingleDateSelection=" + this.isSingleDateSelection + ")";
    }
}
