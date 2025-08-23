package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.fp3;
import md0.g31;
import md0.j31;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsFragment;

/* compiled from: BagsClientActionFragment.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u0001:\u0015.1,9>DA57OLIR4S3T-*U/B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b-\u0010;R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u0010<\u001a\u0004\b3\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b9\u0010@R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b5\u0010CR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b*\u0010FR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b,\u0010G\u001a\u0004\b/\u0010HR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bD\u0010KR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bA\u0010NR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b>\u0010Q¨\u0006V"}, m122960d2 = {"Lmp/a;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lmp/a$a;", "analyticsList", "Lmp/a$b;", "egcsAnalytics", "Lmp/a$n;", "onFlightsTriggerDialogOrSheetAction", "Lmp/a$i;", "onFlightsCreditSelectionAction", "Lmp/a$k;", "onFlightsResourceLinkAction", "Lmp/a$m;", "onFlightsSelectionAction", "Lmp/a$l;", "onFlightsSearchCriteriaChangeAction", "Lmp/a$h;", "onFlightsBoundNavigation", "Lmp/a$j;", "onFlightsNavigateToDetails", "Lmp/a$q;", "onMultiItemSelectProducts", "Lmp/a$p;", "onMultiItemSelectPackage", "Lmp/a$o;", "onInsuranceSwitchToggleAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmp/a$n;Lmp/a$i;Lmp/a$k;Lmp/a$m;Lmp/a$l;Lmp/a$h;Lmp/a$j;Lmp/a$q;Lmp/a$p;Lmp/a$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lmp/a$n;", "j", "()Lmp/a$n;", "i", "Lmp/a$i;", "()Lmp/a$i;", "Lmp/a$k;", "()Lmp/a$k;", "k", "Lmp/a$m;", "()Lmp/a$m;", "l", "Lmp/a$l;", "()Lmp/a$l;", "m", "Lmp/a$h;", "()Lmp/a$h;", "Lmp/a$j;", "()Lmp/a$j;", "o", "Lmp/a$q;", "()Lmp/a$q;", "p", "Lmp/a$p;", "()Lmp/a$p;", "q", "Lmp/a$o;", "()Lmp/a$o;", "s", "t", "r", "u", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BagsClientActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AnalyticsList> analyticsList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsAnalytic> egcsAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnFlightsTriggerDialogOrSheetAction onFlightsTriggerDialogOrSheetAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnFlightsCreditSelectionAction onFlightsCreditSelectionAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OnFlightsResourceLinkAction onFlightsResourceLinkAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final OnFlightsSelectionAction onFlightsSelectionAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final OnFlightsSearchCriteriaChangeAction onFlightsSearchCriteriaChangeAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final OnFlightsBoundNavigation onFlightsBoundNavigation;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final OnFlightsNavigateToDetails onFlightsNavigateToDetails;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final OnMultiItemSelectProducts onMultiItemSelectProducts;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final OnMultiItemSelectPackage onMultiItemSelectPackage;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final OnInsuranceSwitchToggleAction onInsuranceSwitchToggleAction;

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$a;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$a, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalyticsFragment clientSideAnalyticsFragment;

        public AnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalyticsFragment clientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsFragment, "clientSideAnalyticsFragment");
            this.__typename = __typename;
            this.clientSideAnalyticsFragment = clientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalyticsFragment getClientSideAnalyticsFragment() {
            return this.clientSideAnalyticsFragment;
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
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsFragment, analyticsList.clientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", clientSideAnalyticsFragment=" + this.clientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$b;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$b, reason: from toString */
    public static final /* data */ class EgcsAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsAnalytic)) {
                return false;
            }
            EgcsAnalytic egcsAnalytic = (EgcsAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$c;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$c, reason: from toString */
    public static final /* data */ class EgcsOnClickAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsOnClickAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsOnClickAnalytic)) {
                return false;
            }
            EgcsOnClickAnalytic egcsOnClickAnalytic = (EgcsOnClickAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsOnClickAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsOnClickAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsOnClickAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lmp/a$d;", "", "", "offerToken", "", "productTokens", "Lmp/a$u;", "travelers", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$d, reason: from toString */
    public static final /* data */ class FlightNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> productTokens;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Traveler> travelers;

        public FlightNaturalKey(@NotNull String offerToken, @NotNull List<String> productTokens, @NotNull List<Traveler> travelers) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(productTokens, "productTokens");
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            this.offerToken = offerToken;
            this.productTokens = productTokens;
            this.travelers = travelers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m165553b() {
            return this.productTokens;
        }

        @NotNull
        /* renamed from: c */
        public final List<Traveler> m165554c() {
            return this.travelers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightNaturalKey)) {
                return false;
            }
            FlightNaturalKey flightNaturalKey = (FlightNaturalKey) other;
            return Intrinsics.m123810e(this.offerToken, flightNaturalKey.offerToken) && Intrinsics.m123810e(this.productTokens, flightNaturalKey.productTokens) && Intrinsics.m123810e(this.travelers, flightNaturalKey.travelers);
        }

        public int hashCode() {
            return (((this.offerToken.hashCode() * 31) + this.productTokens.hashCode()) * 31) + this.travelers.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightNaturalKey(offerToken=" + this.offerToken + ", productTokens=" + this.productTokens + ", travelers=" + this.travelers + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmp/a$e;", "", "Lmp/a$d;", "flightNaturalKey", "<init>", "(Lmp/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/a$d;", "()Lmp/a$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$e, reason: from toString */
    public static final /* data */ class FlightsOfferNaturalKeys {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public FlightsOfferNaturalKeys(@NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsOfferNaturalKeys) && Intrinsics.m123810e(this.flightNaturalKey, ((FlightsOfferNaturalKeys) other).flightNaturalKey);
        }

        public int hashCode() {
            return this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsOfferNaturalKeys(flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lmp/a$f;", "", "", "freePmpCustomerPlacement", "selectedProductId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$f, reason: from toString */
    public static final /* data */ class InsuranceCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String freePmpCustomerPlacement;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String selectedProductId;

        public InsuranceCriteria(String str, String str2) {
            this.freePmpCustomerPlacement = str;
            this.selectedProductId = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getFreePmpCustomerPlacement() {
            return this.freePmpCustomerPlacement;
        }

        /* renamed from: b, reason: from getter */
        public final String getSelectedProductId() {
            return this.selectedProductId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InsuranceCriteria)) {
                return false;
            }
            InsuranceCriteria insuranceCriteria = (InsuranceCriteria) other;
            return Intrinsics.m123810e(this.freePmpCustomerPlacement, insuranceCriteria.freePmpCustomerPlacement) && Intrinsics.m123810e(this.selectedProductId, insuranceCriteria.selectedProductId);
        }

        public int hashCode() {
            String str = this.freePmpCustomerPlacement;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.selectedProductId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InsuranceCriteria(freePmpCustomerPlacement=" + this.freePmpCustomerPlacement + ", selectedProductId=" + this.selectedProductId + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$g;", "", "", "__typename", "Lke/x1;", "httpURI", "<init>", "(Ljava/lang/String;Lke/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/x1;", "()Lke/x1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$g, reason: from toString */
    public static final /* data */ class NextPage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HttpURI httpURI;

        public NextPage(@NotNull String __typename, HttpURI httpURI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.httpURI = httpURI;
        }

        /* renamed from: a, reason: from getter */
        public final HttpURI getHttpURI() {
            return this.httpURI;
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
            if (!(other instanceof NextPage)) {
                return false;
            }
            NextPage nextPage = (NextPage) other;
            return Intrinsics.m123810e(this.__typename, nextPage.__typename) && Intrinsics.m123810e(this.httpURI, nextPage.httpURI);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            HttpURI httpURI = this.httpURI;
            return iHashCode + (httpURI == null ? 0 : httpURI.hashCode());
        }

        @NotNull
        public String toString() {
            return "NextPage(__typename=" + this.__typename + ", httpURI=" + this.httpURI + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lmp/a$h;", "", "", "jcid", "mipt", "pageId", "stepIndicatorJcid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$h, reason: from toString */
    public static final /* data */ class OnFlightsBoundNavigation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String jcid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String mipt;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepIndicatorJcid;

        public OnFlightsBoundNavigation(@NotNull String jcid, String str, @NotNull String pageId, @NotNull String stepIndicatorJcid) {
            Intrinsics.checkNotNullParameter(jcid, "jcid");
            Intrinsics.checkNotNullParameter(pageId, "pageId");
            Intrinsics.checkNotNullParameter(stepIndicatorJcid, "stepIndicatorJcid");
            this.jcid = jcid;
            this.mipt = str;
            this.pageId = pageId;
            this.stepIndicatorJcid = stepIndicatorJcid;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getJcid() {
            return this.jcid;
        }

        /* renamed from: b, reason: from getter */
        public final String getMipt() {
            return this.mipt;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageId() {
            return this.pageId;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getStepIndicatorJcid() {
            return this.stepIndicatorJcid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsBoundNavigation)) {
                return false;
            }
            OnFlightsBoundNavigation onFlightsBoundNavigation = (OnFlightsBoundNavigation) other;
            return Intrinsics.m123810e(this.jcid, onFlightsBoundNavigation.jcid) && Intrinsics.m123810e(this.mipt, onFlightsBoundNavigation.mipt) && Intrinsics.m123810e(this.pageId, onFlightsBoundNavigation.pageId) && Intrinsics.m123810e(this.stepIndicatorJcid, onFlightsBoundNavigation.stepIndicatorJcid);
        }

        public int hashCode() {
            int iHashCode = this.jcid.hashCode() * 31;
            String str = this.mipt;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.pageId.hashCode()) * 31) + this.stepIndicatorJcid.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsBoundNavigation(jcid=" + this.jcid + ", mipt=" + this.mipt + ", pageId=" + this.pageId + ", stepIndicatorJcid=" + this.stepIndicatorJcid + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lmp/a$i;", "", "", UrlParamsAndKeys.obidParam, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$i, reason: from toString */
    public static final /* data */ class OnFlightsCreditSelectionAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String originalBookingId;

        public OnFlightsCreditSelectionAction(@NotNull String originalBookingId) {
            Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
            this.originalBookingId = originalBookingId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOriginalBookingId() {
            return this.originalBookingId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsCreditSelectionAction) && Intrinsics.m123810e(this.originalBookingId, ((OnFlightsCreditSelectionAction) other).originalBookingId);
        }

        public int hashCode() {
            return this.originalBookingId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsCreditSelectionAction(originalBookingId=" + this.originalBookingId + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmp/a$j;", "", "", "dialogId", "Lmp/a$g;", "nextPage", "Lmp/a$r;", "packagesUrl", "<init>", "(Ljava/lang/String;Lmp/a$g;Lmp/a$r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/a$g;", "()Lmp/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmp/a$r;", "()Lmp/a$r;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$j, reason: from toString */
    public static final /* data */ class OnFlightsNavigateToDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dialogId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final NextPage nextPage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PackagesUrl packagesUrl;

        public OnFlightsNavigateToDetails(@NotNull String dialogId, @NotNull NextPage nextPage, PackagesUrl packagesUrl) {
            Intrinsics.checkNotNullParameter(dialogId, "dialogId");
            Intrinsics.checkNotNullParameter(nextPage, "nextPage");
            this.dialogId = dialogId;
            this.nextPage = nextPage;
            this.packagesUrl = packagesUrl;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDialogId() {
            return this.dialogId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final NextPage getNextPage() {
            return this.nextPage;
        }

        /* renamed from: c, reason: from getter */
        public final PackagesUrl getPackagesUrl() {
            return this.packagesUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsNavigateToDetails)) {
                return false;
            }
            OnFlightsNavigateToDetails onFlightsNavigateToDetails = (OnFlightsNavigateToDetails) other;
            return Intrinsics.m123810e(this.dialogId, onFlightsNavigateToDetails.dialogId) && Intrinsics.m123810e(this.nextPage, onFlightsNavigateToDetails.nextPage) && Intrinsics.m123810e(this.packagesUrl, onFlightsNavigateToDetails.packagesUrl);
        }

        public int hashCode() {
            int iHashCode = ((this.dialogId.hashCode() * 31) + this.nextPage.hashCode()) * 31;
            PackagesUrl packagesUrl = this.packagesUrl;
            return iHashCode + (packagesUrl == null ? 0 : packagesUrl.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnFlightsNavigateToDetails(dialogId=" + this.dialogId + ", nextPage=" + this.nextPage + ", packagesUrl=" + this.packagesUrl + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lmp/a$k;", "", "Lmp/a$s;", "resource", "", "Lmp/a$c;", "egcsOnClickAnalytics", "<init>", "(Lmp/a$s;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/a$s;", "b", "()Lmp/a$s;", "Ljava/util/List;", "()Ljava/util/List;", "getEgcsOnClickAnalytics$annotations", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$k, reason: from toString */
    public static final /* data */ class OnFlightsResourceLinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource resource;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<EgcsOnClickAnalytic> egcsOnClickAnalytics;

        public OnFlightsResourceLinkAction(@NotNull Resource resource, List<EgcsOnClickAnalytic> list) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.resource = resource;
            this.egcsOnClickAnalytics = list;
        }

        /* renamed from: a */
        public final List<EgcsOnClickAnalytic> m165568a() {
            return this.egcsOnClickAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Resource getResource() {
            return this.resource;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsResourceLinkAction)) {
                return false;
            }
            OnFlightsResourceLinkAction onFlightsResourceLinkAction = (OnFlightsResourceLinkAction) other;
            return Intrinsics.m123810e(this.resource, onFlightsResourceLinkAction.resource) && Intrinsics.m123810e(this.egcsOnClickAnalytics, onFlightsResourceLinkAction.egcsOnClickAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.resource.hashCode() * 31;
            List<EgcsOnClickAnalytic> list = this.egcsOnClickAnalytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnFlightsResourceLinkAction(resource=" + this.resource + ", egcsOnClickAnalytics=" + this.egcsOnClickAnalytics + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmp/a$l;", "", "Lmp/a$t;", "searchCriteria", "<init>", "(Lmp/a$t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/a$t;", "()Lmp/a$t;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$l, reason: from toString */
    public static final /* data */ class OnFlightsSearchCriteriaChangeAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SearchCriteria searchCriteria;

        public OnFlightsSearchCriteriaChangeAction(SearchCriteria searchCriteria) {
            this.searchCriteria = searchCriteria;
        }

        /* renamed from: a, reason: from getter */
        public final SearchCriteria getSearchCriteria() {
            return this.searchCriteria;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsSearchCriteriaChangeAction) && Intrinsics.m123810e(this.searchCriteria, ((OnFlightsSearchCriteriaChangeAction) other).searchCriteria);
        }

        public int hashCode() {
            SearchCriteria searchCriteria = this.searchCriteria;
            if (searchCriteria == null) {
                return 0;
            }
            return searchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsSearchCriteriaChangeAction(searchCriteria=" + this.searchCriteria + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lmp/a$m;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$m, reason: from toString */
    public static final /* data */ class OnFlightsSelectionAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public OnFlightsSelectionAction(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsSelectionAction) && Intrinsics.m123810e(this.value, ((OnFlightsSelectionAction) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsSelectionAction(value=" + this.value + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmp/a$n;", "", "Lmd0/g31;", "dialogAction", "Lmd0/j31;", "dialogTriggerDialogId", "<init>", "(Lmd0/g31;Lmd0/j31;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/g31;", "()Lmd0/g31;", "b", "Lmd0/j31;", "()Lmd0/j31;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$n, reason: from toString */
    public static final /* data */ class OnFlightsTriggerDialogOrSheetAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final g31 dialogAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final j31 dialogTriggerDialogId;

        public OnFlightsTriggerDialogOrSheetAction(@NotNull g31 dialogAction, @NotNull j31 dialogTriggerDialogId) {
            Intrinsics.checkNotNullParameter(dialogAction, "dialogAction");
            Intrinsics.checkNotNullParameter(dialogTriggerDialogId, "dialogTriggerDialogId");
            this.dialogAction = dialogAction;
            this.dialogTriggerDialogId = dialogTriggerDialogId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final g31 getDialogAction() {
            return this.dialogAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final j31 getDialogTriggerDialogId() {
            return this.dialogTriggerDialogId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsTriggerDialogOrSheetAction)) {
                return false;
            }
            OnFlightsTriggerDialogOrSheetAction onFlightsTriggerDialogOrSheetAction = (OnFlightsTriggerDialogOrSheetAction) other;
            return this.dialogAction == onFlightsTriggerDialogOrSheetAction.dialogAction && this.dialogTriggerDialogId == onFlightsTriggerDialogOrSheetAction.dialogTriggerDialogId;
        }

        public int hashCode() {
            return (this.dialogAction.hashCode() * 31) + this.dialogTriggerDialogId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsTriggerDialogOrSheetAction(dialogAction=" + this.dialogAction + ", dialogTriggerDialogId=" + this.dialogTriggerDialogId + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lmp/a$o;", "", "Lmp/a$f;", "insuranceCriteria", "", "jcidValue", "checkedAccessibilityAnnouncement", "uncheckedAccessibilityAnnouncement", "<init>", "(Lmp/a$f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/a$f;", "b", "()Lmp/a$f;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$o, reason: from toString */
    public static final /* data */ class OnInsuranceSwitchToggleAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final InsuranceCriteria insuranceCriteria;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String jcidValue;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String checkedAccessibilityAnnouncement;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String uncheckedAccessibilityAnnouncement;

        public OnInsuranceSwitchToggleAction(InsuranceCriteria insuranceCriteria, String str, String str2, String str3) {
            this.insuranceCriteria = insuranceCriteria;
            this.jcidValue = str;
            this.checkedAccessibilityAnnouncement = str2;
            this.uncheckedAccessibilityAnnouncement = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getCheckedAccessibilityAnnouncement() {
            return this.checkedAccessibilityAnnouncement;
        }

        /* renamed from: b, reason: from getter */
        public final InsuranceCriteria getInsuranceCriteria() {
            return this.insuranceCriteria;
        }

        /* renamed from: c, reason: from getter */
        public final String getJcidValue() {
            return this.jcidValue;
        }

        /* renamed from: d, reason: from getter */
        public final String getUncheckedAccessibilityAnnouncement() {
            return this.uncheckedAccessibilityAnnouncement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnInsuranceSwitchToggleAction)) {
                return false;
            }
            OnInsuranceSwitchToggleAction onInsuranceSwitchToggleAction = (OnInsuranceSwitchToggleAction) other;
            return Intrinsics.m123810e(this.insuranceCriteria, onInsuranceSwitchToggleAction.insuranceCriteria) && Intrinsics.m123810e(this.jcidValue, onInsuranceSwitchToggleAction.jcidValue) && Intrinsics.m123810e(this.checkedAccessibilityAnnouncement, onInsuranceSwitchToggleAction.checkedAccessibilityAnnouncement) && Intrinsics.m123810e(this.uncheckedAccessibilityAnnouncement, onInsuranceSwitchToggleAction.uncheckedAccessibilityAnnouncement);
        }

        public int hashCode() {
            InsuranceCriteria insuranceCriteria = this.insuranceCriteria;
            int iHashCode = (insuranceCriteria == null ? 0 : insuranceCriteria.hashCode()) * 31;
            String str = this.jcidValue;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.checkedAccessibilityAnnouncement;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.uncheckedAccessibilityAnnouncement;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnInsuranceSwitchToggleAction(insuranceCriteria=" + this.insuranceCriteria + ", jcidValue=" + this.jcidValue + ", checkedAccessibilityAnnouncement=" + this.checkedAccessibilityAnnouncement + ", uncheckedAccessibilityAnnouncement=" + this.uncheckedAccessibilityAnnouncement + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lmp/a$p;", "", "", "packageOfferId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$p, reason: from toString */
    public static final /* data */ class OnMultiItemSelectPackage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String packageOfferId;

        public OnMultiItemSelectPackage(@NotNull String packageOfferId) {
            Intrinsics.checkNotNullParameter(packageOfferId, "packageOfferId");
            this.packageOfferId = packageOfferId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPackageOfferId() {
            return this.packageOfferId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMultiItemSelectPackage) && Intrinsics.m123810e(this.packageOfferId, ((OnMultiItemSelectPackage) other).packageOfferId);
        }

        public int hashCode() {
            return this.packageOfferId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSelectPackage(packageOfferId=" + this.packageOfferId + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lmp/a$q;", "", "Lmp/a$e;", "flightsOfferNaturalKeys", "", "multiItemPriceToken", "multiItemSessionId", "<init>", "(Lmp/a$e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/a$e;", "()Lmp/a$e;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$q, reason: from toString */
    public static final /* data */ class OnMultiItemSelectProducts {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsOfferNaturalKeys flightsOfferNaturalKeys;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String multiItemPriceToken;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String multiItemSessionId;

        public OnMultiItemSelectProducts(@NotNull FlightsOfferNaturalKeys flightsOfferNaturalKeys, String str, @NotNull String multiItemSessionId) {
            Intrinsics.checkNotNullParameter(flightsOfferNaturalKeys, "flightsOfferNaturalKeys");
            Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
            this.flightsOfferNaturalKeys = flightsOfferNaturalKeys;
            this.multiItemPriceToken = str;
            this.multiItemSessionId = multiItemSessionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsOfferNaturalKeys getFlightsOfferNaturalKeys() {
            return this.flightsOfferNaturalKeys;
        }

        /* renamed from: b, reason: from getter */
        public final String getMultiItemPriceToken() {
            return this.multiItemPriceToken;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMultiItemSessionId() {
            return this.multiItemSessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMultiItemSelectProducts)) {
                return false;
            }
            OnMultiItemSelectProducts onMultiItemSelectProducts = (OnMultiItemSelectProducts) other;
            return Intrinsics.m123810e(this.flightsOfferNaturalKeys, onMultiItemSelectProducts.flightsOfferNaturalKeys) && Intrinsics.m123810e(this.multiItemPriceToken, onMultiItemSelectProducts.multiItemPriceToken) && Intrinsics.m123810e(this.multiItemSessionId, onMultiItemSelectProducts.multiItemSessionId);
        }

        public int hashCode() {
            int iHashCode = this.flightsOfferNaturalKeys.hashCode() * 31;
            String str = this.multiItemPriceToken;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.multiItemSessionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSelectProducts(flightsOfferNaturalKeys=" + this.flightsOfferNaturalKeys + ", multiItemPriceToken=" + this.multiItemPriceToken + ", multiItemSessionId=" + this.multiItemSessionId + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$r;", "", "", "__typename", "Lke/x1;", "httpURI", "<init>", "(Ljava/lang/String;Lke/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/x1;", "()Lke/x1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$r, reason: from toString */
    public static final /* data */ class PackagesUrl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HttpURI httpURI;

        public PackagesUrl(@NotNull String __typename, HttpURI httpURI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.httpURI = httpURI;
        }

        /* renamed from: a, reason: from getter */
        public final HttpURI getHttpURI() {
            return this.httpURI;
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
            if (!(other instanceof PackagesUrl)) {
                return false;
            }
            PackagesUrl packagesUrl = (PackagesUrl) other;
            return Intrinsics.m123810e(this.__typename, packagesUrl.__typename) && Intrinsics.m123810e(this.httpURI, packagesUrl.httpURI);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            HttpURI httpURI = this.httpURI;
            return iHashCode + (httpURI == null ? 0 : httpURI.hashCode());
        }

        @NotNull
        public String toString() {
            return "PackagesUrl(__typename=" + this.__typename + ", httpURI=" + this.httpURI + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$s;", "", "", "__typename", "Lke/x1;", "httpURI", "<init>", "(Ljava/lang/String;Lke/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/x1;", "()Lke/x1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$s, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HttpURI httpURI;

        public Resource(@NotNull String __typename, HttpURI httpURI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.httpURI = httpURI;
        }

        /* renamed from: a, reason: from getter */
        public final HttpURI getHttpURI() {
            return this.httpURI;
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
            if (!(other instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) other;
            return Intrinsics.m123810e(this.__typename, resource.__typename) && Intrinsics.m123810e(this.httpURI, resource.httpURI);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            HttpURI httpURI = this.httpURI;
            return iHashCode + (httpURI == null ? 0 : httpURI.hashCode());
        }

        @NotNull
        public String toString() {
            return "Resource(__typename=" + this.__typename + ", httpURI=" + this.httpURI + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/a$t;", "", "", "__typename", "Lmp/m6;", "searchCriteriaFragment", "<init>", "(Ljava/lang/String;Lmp/m6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/m6;", "()Lmp/m6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$t, reason: from toString */
    public static final /* data */ class SearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchCriteriaFragment searchCriteriaFragment;

        public SearchCriteria(@NotNull String __typename, @NotNull SearchCriteriaFragment searchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchCriteriaFragment, "searchCriteriaFragment");
            this.__typename = __typename;
            this.searchCriteriaFragment = searchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchCriteriaFragment getSearchCriteriaFragment() {
            return this.searchCriteriaFragment;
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
            if (!(other instanceof SearchCriteria)) {
                return false;
            }
            SearchCriteria searchCriteria = (SearchCriteria) other;
            return Intrinsics.m123810e(this.__typename, searchCriteria.__typename) && Intrinsics.m123810e(this.searchCriteriaFragment, searchCriteria.searchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchCriteria(__typename=" + this.__typename + ", searchCriteriaFragment=" + this.searchCriteriaFragment + ")";
        }
    }

    /* compiled from: BagsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lmp/a$u;", "", "", "age", "Lmd0/fp3;", "type", "<init>", "(Ljava/lang/Integer;Lmd0/fp3;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Lmd0/fp3;", "()Lmd0/fp3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.a$u, reason: from toString */
    public static final /* data */ class Traveler {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Integer age;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final fp3 type;

        public Traveler(Integer num, @NotNull fp3 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.age = num;
            this.type = type;
        }

        /* renamed from: a, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final fp3 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Traveler)) {
                return false;
            }
            Traveler traveler = (Traveler) other;
            return Intrinsics.m123810e(this.age, traveler.age) && this.type == traveler.type;
        }

        public int hashCode() {
            Integer num = this.age;
            return ((num == null ? 0 : num.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "Traveler(age=" + this.age + ", type=" + this.type + ")";
        }
    }

    public BagsClientActionFragment(@NotNull String __typename, String str, @NotNull List<AnalyticsList> analyticsList, @NotNull List<EgcsAnalytic> egcsAnalytics, OnFlightsTriggerDialogOrSheetAction onFlightsTriggerDialogOrSheetAction, OnFlightsCreditSelectionAction onFlightsCreditSelectionAction, OnFlightsResourceLinkAction onFlightsResourceLinkAction, OnFlightsSelectionAction onFlightsSelectionAction, OnFlightsSearchCriteriaChangeAction onFlightsSearchCriteriaChangeAction, OnFlightsBoundNavigation onFlightsBoundNavigation, OnFlightsNavigateToDetails onFlightsNavigateToDetails, OnMultiItemSelectProducts onMultiItemSelectProducts, OnMultiItemSelectPackage onMultiItemSelectPackage, OnInsuranceSwitchToggleAction onInsuranceSwitchToggleAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(egcsAnalytics, "egcsAnalytics");
        this.__typename = __typename;
        this.accessibility = str;
        this.analyticsList = analyticsList;
        this.egcsAnalytics = egcsAnalytics;
        this.onFlightsTriggerDialogOrSheetAction = onFlightsTriggerDialogOrSheetAction;
        this.onFlightsCreditSelectionAction = onFlightsCreditSelectionAction;
        this.onFlightsResourceLinkAction = onFlightsResourceLinkAction;
        this.onFlightsSelectionAction = onFlightsSelectionAction;
        this.onFlightsSearchCriteriaChangeAction = onFlightsSearchCriteriaChangeAction;
        this.onFlightsBoundNavigation = onFlightsBoundNavigation;
        this.onFlightsNavigateToDetails = onFlightsNavigateToDetails;
        this.onMultiItemSelectProducts = onMultiItemSelectProducts;
        this.onMultiItemSelectPackage = onMultiItemSelectPackage;
        this.onInsuranceSwitchToggleAction = onInsuranceSwitchToggleAction;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<AnalyticsList> m165533b() {
        return this.analyticsList;
    }

    @NotNull
    /* renamed from: c */
    public final List<EgcsAnalytic> m165534c() {
        return this.egcsAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final OnFlightsBoundNavigation getOnFlightsBoundNavigation() {
        return this.onFlightsBoundNavigation;
    }

    /* renamed from: e, reason: from getter */
    public final OnFlightsCreditSelectionAction getOnFlightsCreditSelectionAction() {
        return this.onFlightsCreditSelectionAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagsClientActionFragment)) {
            return false;
        }
        BagsClientActionFragment bagsClientActionFragment = (BagsClientActionFragment) other;
        return Intrinsics.m123810e(this.__typename, bagsClientActionFragment.__typename) && Intrinsics.m123810e(this.accessibility, bagsClientActionFragment.accessibility) && Intrinsics.m123810e(this.analyticsList, bagsClientActionFragment.analyticsList) && Intrinsics.m123810e(this.egcsAnalytics, bagsClientActionFragment.egcsAnalytics) && Intrinsics.m123810e(this.onFlightsTriggerDialogOrSheetAction, bagsClientActionFragment.onFlightsTriggerDialogOrSheetAction) && Intrinsics.m123810e(this.onFlightsCreditSelectionAction, bagsClientActionFragment.onFlightsCreditSelectionAction) && Intrinsics.m123810e(this.onFlightsResourceLinkAction, bagsClientActionFragment.onFlightsResourceLinkAction) && Intrinsics.m123810e(this.onFlightsSelectionAction, bagsClientActionFragment.onFlightsSelectionAction) && Intrinsics.m123810e(this.onFlightsSearchCriteriaChangeAction, bagsClientActionFragment.onFlightsSearchCriteriaChangeAction) && Intrinsics.m123810e(this.onFlightsBoundNavigation, bagsClientActionFragment.onFlightsBoundNavigation) && Intrinsics.m123810e(this.onFlightsNavigateToDetails, bagsClientActionFragment.onFlightsNavigateToDetails) && Intrinsics.m123810e(this.onMultiItemSelectProducts, bagsClientActionFragment.onMultiItemSelectProducts) && Intrinsics.m123810e(this.onMultiItemSelectPackage, bagsClientActionFragment.onMultiItemSelectPackage) && Intrinsics.m123810e(this.onInsuranceSwitchToggleAction, bagsClientActionFragment.onInsuranceSwitchToggleAction);
    }

    /* renamed from: f, reason: from getter */
    public final OnFlightsNavigateToDetails getOnFlightsNavigateToDetails() {
        return this.onFlightsNavigateToDetails;
    }

    /* renamed from: g, reason: from getter */
    public final OnFlightsResourceLinkAction getOnFlightsResourceLinkAction() {
        return this.onFlightsResourceLinkAction;
    }

    /* renamed from: h, reason: from getter */
    public final OnFlightsSearchCriteriaChangeAction getOnFlightsSearchCriteriaChangeAction() {
        return this.onFlightsSearchCriteriaChangeAction;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsList.hashCode()) * 31) + this.egcsAnalytics.hashCode()) * 31;
        OnFlightsTriggerDialogOrSheetAction onFlightsTriggerDialogOrSheetAction = this.onFlightsTriggerDialogOrSheetAction;
        int iHashCode3 = (iHashCode2 + (onFlightsTriggerDialogOrSheetAction == null ? 0 : onFlightsTriggerDialogOrSheetAction.hashCode())) * 31;
        OnFlightsCreditSelectionAction onFlightsCreditSelectionAction = this.onFlightsCreditSelectionAction;
        int iHashCode4 = (iHashCode3 + (onFlightsCreditSelectionAction == null ? 0 : onFlightsCreditSelectionAction.hashCode())) * 31;
        OnFlightsResourceLinkAction onFlightsResourceLinkAction = this.onFlightsResourceLinkAction;
        int iHashCode5 = (iHashCode4 + (onFlightsResourceLinkAction == null ? 0 : onFlightsResourceLinkAction.hashCode())) * 31;
        OnFlightsSelectionAction onFlightsSelectionAction = this.onFlightsSelectionAction;
        int iHashCode6 = (iHashCode5 + (onFlightsSelectionAction == null ? 0 : onFlightsSelectionAction.hashCode())) * 31;
        OnFlightsSearchCriteriaChangeAction onFlightsSearchCriteriaChangeAction = this.onFlightsSearchCriteriaChangeAction;
        int iHashCode7 = (iHashCode6 + (onFlightsSearchCriteriaChangeAction == null ? 0 : onFlightsSearchCriteriaChangeAction.hashCode())) * 31;
        OnFlightsBoundNavigation onFlightsBoundNavigation = this.onFlightsBoundNavigation;
        int iHashCode8 = (iHashCode7 + (onFlightsBoundNavigation == null ? 0 : onFlightsBoundNavigation.hashCode())) * 31;
        OnFlightsNavigateToDetails onFlightsNavigateToDetails = this.onFlightsNavigateToDetails;
        int iHashCode9 = (iHashCode8 + (onFlightsNavigateToDetails == null ? 0 : onFlightsNavigateToDetails.hashCode())) * 31;
        OnMultiItemSelectProducts onMultiItemSelectProducts = this.onMultiItemSelectProducts;
        int iHashCode10 = (iHashCode9 + (onMultiItemSelectProducts == null ? 0 : onMultiItemSelectProducts.hashCode())) * 31;
        OnMultiItemSelectPackage onMultiItemSelectPackage = this.onMultiItemSelectPackage;
        int iHashCode11 = (iHashCode10 + (onMultiItemSelectPackage == null ? 0 : onMultiItemSelectPackage.hashCode())) * 31;
        OnInsuranceSwitchToggleAction onInsuranceSwitchToggleAction = this.onInsuranceSwitchToggleAction;
        return iHashCode11 + (onInsuranceSwitchToggleAction != null ? onInsuranceSwitchToggleAction.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final OnFlightsSelectionAction getOnFlightsSelectionAction() {
        return this.onFlightsSelectionAction;
    }

    /* renamed from: j, reason: from getter */
    public final OnFlightsTriggerDialogOrSheetAction getOnFlightsTriggerDialogOrSheetAction() {
        return this.onFlightsTriggerDialogOrSheetAction;
    }

    /* renamed from: k, reason: from getter */
    public final OnInsuranceSwitchToggleAction getOnInsuranceSwitchToggleAction() {
        return this.onInsuranceSwitchToggleAction;
    }

    /* renamed from: l, reason: from getter */
    public final OnMultiItemSelectPackage getOnMultiItemSelectPackage() {
        return this.onMultiItemSelectPackage;
    }

    /* renamed from: m, reason: from getter */
    public final OnMultiItemSelectProducts getOnMultiItemSelectProducts() {
        return this.onMultiItemSelectProducts;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "BagsClientActionFragment(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", analyticsList=" + this.analyticsList + ", egcsAnalytics=" + this.egcsAnalytics + ", onFlightsTriggerDialogOrSheetAction=" + this.onFlightsTriggerDialogOrSheetAction + ", onFlightsCreditSelectionAction=" + this.onFlightsCreditSelectionAction + ", onFlightsResourceLinkAction=" + this.onFlightsResourceLinkAction + ", onFlightsSelectionAction=" + this.onFlightsSelectionAction + ", onFlightsSearchCriteriaChangeAction=" + this.onFlightsSearchCriteriaChangeAction + ", onFlightsBoundNavigation=" + this.onFlightsBoundNavigation + ", onFlightsNavigateToDetails=" + this.onFlightsNavigateToDetails + ", onMultiItemSelectProducts=" + this.onMultiItemSelectProducts + ", onMultiItemSelectPackage=" + this.onMultiItemSelectPackage + ", onInsuranceSwitchToggleAction=" + this.onInsuranceSwitchToggleAction + ")";
    }
}
