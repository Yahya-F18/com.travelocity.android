package p517pq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p714wr.FlightsClientSideAnalyticsFragment;
import p714wr.FlightsStandardBadgeFragment;
import p714wr.JourneyDetailsExpandableFragment;

/* compiled from: FlightsStandardFareFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\b\"&* $(,/Be\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b \u0010.R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b$\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b(\u00104R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b,\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010!\u001a\u0004\b/\u0010#¨\u00067"}, m122960d2 = {"Lpq/e0;", "Lma/m0;", "", "Lpq/e0$a;", "badges", "Lpq/e0$b;", "changeFlight", "Lpq/e0$c;", "changeFlightDialog", "Lpq/e0$d;", "flightsDetailsAndFaresError", "Lpq/e0$e;", "flightsJourneyInformation", "Lpq/e0$f;", "flightsJourneyPolicies", "Lpq/e0$g;", "journeyHighlights", "Lpq/e0$h;", "onViewedAnalyticsList", "<init>", "(Ljava/util/List;Lpq/e0$b;Lpq/e0$c;Lpq/e0$d;Lpq/e0$e;Lpq/e0$f;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lpq/e0$b;", "b", "()Lpq/e0$b;", PhoneLaunchActivity.TAG, "Lpq/e0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpq/e0$c;", "g", "Lpq/e0$d;", "()Lpq/e0$d;", "h", "Lpq/e0$e;", "()Lpq/e0$e;", "i", "Lpq/e0$f;", "()Lpq/e0$f;", "j", "k", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.e0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsStandardFareFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Badge> badges;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChangeFlight changeFlight;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ChangeFlightDialog changeFlightDialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresError flightsDetailsAndFaresError;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsJourneyInformation flightsJourneyInformation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsJourneyPolicies flightsJourneyPolicies;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyHighlight> journeyHighlights;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<OnViewedAnalyticsList> onViewedAnalyticsList;

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$a;", "", "", "__typename", "Lwr/zd;", "flightsStandardBadgeFragment", "<init>", "(Ljava/lang/String;Lwr/zd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/zd;", "()Lwr/zd;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStandardBadgeFragment flightsStandardBadgeFragment;

        public Badge(@NotNull String __typename, @NotNull FlightsStandardBadgeFragment flightsStandardBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStandardBadgeFragment, "flightsStandardBadgeFragment");
            this.__typename = __typename;
            this.flightsStandardBadgeFragment = flightsStandardBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStandardBadgeFragment getFlightsStandardBadgeFragment() {
            return this.flightsStandardBadgeFragment;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.flightsStandardBadgeFragment, badge.flightsStandardBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStandardBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", flightsStandardBadgeFragment=" + this.flightsStandardBadgeFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$b;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$b, reason: from toString */
    public static final /* data */ class ChangeFlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public ChangeFlight(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof ChangeFlight)) {
                return false;
            }
            ChangeFlight changeFlight = (ChangeFlight) other;
            return Intrinsics.m123810e(this.__typename, changeFlight.__typename) && Intrinsics.m123810e(this.flightsAction, changeFlight.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeFlight(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$c;", "", "", "__typename", "Lpq/e;", "changeFlightDialogFragment", "<init>", "(Ljava/lang/String;Lpq/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpq/e;", "()Lpq/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$c, reason: from toString */
    public static final /* data */ class ChangeFlightDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangeFlightDialogFragment changeFlightDialogFragment;

        public ChangeFlightDialog(@NotNull String __typename, @NotNull ChangeFlightDialogFragment changeFlightDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(changeFlightDialogFragment, "changeFlightDialogFragment");
            this.__typename = __typename;
            this.changeFlightDialogFragment = changeFlightDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChangeFlightDialogFragment getChangeFlightDialogFragment() {
            return this.changeFlightDialogFragment;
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
            if (!(other instanceof ChangeFlightDialog)) {
                return false;
            }
            ChangeFlightDialog changeFlightDialog = (ChangeFlightDialog) other;
            return Intrinsics.m123810e(this.__typename, changeFlightDialog.__typename) && Intrinsics.m123810e(this.changeFlightDialogFragment, changeFlightDialog.changeFlightDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.changeFlightDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeFlightDialog(__typename=" + this.__typename + ", changeFlightDialogFragment=" + this.changeFlightDialogFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$d;", "", "", "__typename", "Lpq/s;", "flightsDetailsAndFaresErrorFragment", "<init>", "(Ljava/lang/String;Lpq/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpq/s;", "()Lpq/s;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$d, reason: from toString */
    public static final /* data */ class FlightsDetailsAndFaresError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailsAndFaresErrorFragment flightsDetailsAndFaresErrorFragment;

        public FlightsDetailsAndFaresError(@NotNull String __typename, @NotNull FlightsDetailsAndFaresErrorFragment flightsDetailsAndFaresErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailsAndFaresErrorFragment, "flightsDetailsAndFaresErrorFragment");
            this.__typename = __typename;
            this.flightsDetailsAndFaresErrorFragment = flightsDetailsAndFaresErrorFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresErrorFragment getFlightsDetailsAndFaresErrorFragment() {
            return this.flightsDetailsAndFaresErrorFragment;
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
            if (!(other instanceof FlightsDetailsAndFaresError)) {
                return false;
            }
            FlightsDetailsAndFaresError flightsDetailsAndFaresError = (FlightsDetailsAndFaresError) other;
            return Intrinsics.m123810e(this.__typename, flightsDetailsAndFaresError.__typename) && Intrinsics.m123810e(this.flightsDetailsAndFaresErrorFragment, flightsDetailsAndFaresError.flightsDetailsAndFaresErrorFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailsAndFaresErrorFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetailsAndFaresError(__typename=" + this.__typename + ", flightsDetailsAndFaresErrorFragment=" + this.flightsDetailsAndFaresErrorFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$e;", "", "", "__typename", "Lwr/th;", "journeyDetailsExpandableFragment", "<init>", "(Ljava/lang/String;Lwr/th;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/th;", "()Lwr/th;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$e, reason: from toString */
    public static final /* data */ class FlightsJourneyInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;

        public FlightsJourneyInformation(@NotNull String __typename, @NotNull JourneyDetailsExpandableFragment journeyDetailsExpandableFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(journeyDetailsExpandableFragment, "journeyDetailsExpandableFragment");
            this.__typename = __typename;
            this.journeyDetailsExpandableFragment = journeyDetailsExpandableFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final JourneyDetailsExpandableFragment getJourneyDetailsExpandableFragment() {
            return this.journeyDetailsExpandableFragment;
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
            if (!(other instanceof FlightsJourneyInformation)) {
                return false;
            }
            FlightsJourneyInformation flightsJourneyInformation = (FlightsJourneyInformation) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyInformation.__typename) && Intrinsics.m123810e(this.journeyDetailsExpandableFragment, flightsJourneyInformation.journeyDetailsExpandableFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.journeyDetailsExpandableFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyInformation(__typename=" + this.__typename + ", journeyDetailsExpandableFragment=" + this.journeyDetailsExpandableFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$f;", "", "", "__typename", "Lpq/w;", "flightsJourneyPoliciesFragment", "<init>", "(Ljava/lang/String;Lpq/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpq/w;", "()Lpq/w;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$f, reason: from toString */
    public static final /* data */ class FlightsJourneyPolicies {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyPoliciesFragment flightsJourneyPoliciesFragment;

        public FlightsJourneyPolicies(@NotNull String __typename, @NotNull FlightsJourneyPoliciesFragment flightsJourneyPoliciesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyPoliciesFragment, "flightsJourneyPoliciesFragment");
            this.__typename = __typename;
            this.flightsJourneyPoliciesFragment = flightsJourneyPoliciesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyPoliciesFragment getFlightsJourneyPoliciesFragment() {
            return this.flightsJourneyPoliciesFragment;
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
            if (!(other instanceof FlightsJourneyPolicies)) {
                return false;
            }
            FlightsJourneyPolicies flightsJourneyPolicies = (FlightsJourneyPolicies) other;
            return Intrinsics.m123810e(this.__typename, flightsJourneyPolicies.__typename) && Intrinsics.m123810e(this.flightsJourneyPoliciesFragment, flightsJourneyPolicies.flightsJourneyPoliciesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyPoliciesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyPolicies(__typename=" + this.__typename + ", flightsJourneyPoliciesFragment=" + this.flightsJourneyPoliciesFragment + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$g;", "", "", "__typename", "Lpq/i1;", "standardOfferJourneyHighlights", "<init>", "(Ljava/lang/String;Lpq/i1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpq/i1;", "()Lpq/i1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$g, reason: from toString */
    public static final /* data */ class JourneyHighlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final StandardOfferJourneyHighlights standardOfferJourneyHighlights;

        public JourneyHighlight(@NotNull String __typename, @NotNull StandardOfferJourneyHighlights standardOfferJourneyHighlights) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(standardOfferJourneyHighlights, "standardOfferJourneyHighlights");
            this.__typename = __typename;
            this.standardOfferJourneyHighlights = standardOfferJourneyHighlights;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final StandardOfferJourneyHighlights getStandardOfferJourneyHighlights() {
            return this.standardOfferJourneyHighlights;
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
            if (!(other instanceof JourneyHighlight)) {
                return false;
            }
            JourneyHighlight journeyHighlight = (JourneyHighlight) other;
            return Intrinsics.m123810e(this.__typename, journeyHighlight.__typename) && Intrinsics.m123810e(this.standardOfferJourneyHighlights, journeyHighlight.standardOfferJourneyHighlights);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.standardOfferJourneyHighlights.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyHighlight(__typename=" + this.__typename + ", standardOfferJourneyHighlights=" + this.standardOfferJourneyHighlights + ")";
        }
    }

    /* compiled from: FlightsStandardFareFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpq/e0$h;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.e0$h, reason: from toString */
    public static final /* data */ class OnViewedAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public OnViewedAnalyticsList(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClientSideAnalyticsFragment, "flightsClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClientSideAnalyticsFragment = flightsClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClientSideAnalyticsFragment getFlightsClientSideAnalyticsFragment() {
            return this.flightsClientSideAnalyticsFragment;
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
            if (!(other instanceof OnViewedAnalyticsList)) {
                return false;
            }
            OnViewedAnalyticsList onViewedAnalyticsList = (OnViewedAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, onViewedAnalyticsList.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, onViewedAnalyticsList.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnViewedAnalyticsList(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    public FlightsStandardFareFragment(List<Badge> list, @NotNull ChangeFlight changeFlight, ChangeFlightDialog changeFlightDialog, FlightsDetailsAndFaresError flightsDetailsAndFaresError, FlightsJourneyInformation flightsJourneyInformation, FlightsJourneyPolicies flightsJourneyPolicies, @NotNull List<JourneyHighlight> journeyHighlights, List<OnViewedAnalyticsList> list2) {
        Intrinsics.checkNotNullParameter(changeFlight, "changeFlight");
        Intrinsics.checkNotNullParameter(journeyHighlights, "journeyHighlights");
        this.badges = list;
        this.changeFlight = changeFlight;
        this.changeFlightDialog = changeFlightDialog;
        this.flightsDetailsAndFaresError = flightsDetailsAndFaresError;
        this.flightsJourneyInformation = flightsJourneyInformation;
        this.flightsJourneyPolicies = flightsJourneyPolicies;
        this.journeyHighlights = journeyHighlights;
        this.onViewedAnalyticsList = list2;
    }

    /* renamed from: a */
    public final List<Badge> m190029a() {
        return this.badges;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ChangeFlight getChangeFlight() {
        return this.changeFlight;
    }

    /* renamed from: c, reason: from getter */
    public final ChangeFlightDialog getChangeFlightDialog() {
        return this.changeFlightDialog;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsDetailsAndFaresError getFlightsDetailsAndFaresError() {
        return this.flightsDetailsAndFaresError;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsJourneyInformation getFlightsJourneyInformation() {
        return this.flightsJourneyInformation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsStandardFareFragment)) {
            return false;
        }
        FlightsStandardFareFragment flightsStandardFareFragment = (FlightsStandardFareFragment) other;
        return Intrinsics.m123810e(this.badges, flightsStandardFareFragment.badges) && Intrinsics.m123810e(this.changeFlight, flightsStandardFareFragment.changeFlight) && Intrinsics.m123810e(this.changeFlightDialog, flightsStandardFareFragment.changeFlightDialog) && Intrinsics.m123810e(this.flightsDetailsAndFaresError, flightsStandardFareFragment.flightsDetailsAndFaresError) && Intrinsics.m123810e(this.flightsJourneyInformation, flightsStandardFareFragment.flightsJourneyInformation) && Intrinsics.m123810e(this.flightsJourneyPolicies, flightsStandardFareFragment.flightsJourneyPolicies) && Intrinsics.m123810e(this.journeyHighlights, flightsStandardFareFragment.journeyHighlights) && Intrinsics.m123810e(this.onViewedAnalyticsList, flightsStandardFareFragment.onViewedAnalyticsList);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsJourneyPolicies getFlightsJourneyPolicies() {
        return this.flightsJourneyPolicies;
    }

    @NotNull
    /* renamed from: g */
    public final List<JourneyHighlight> m190035g() {
        return this.journeyHighlights;
    }

    /* renamed from: h */
    public final List<OnViewedAnalyticsList> m190036h() {
        return this.onViewedAnalyticsList;
    }

    public int hashCode() {
        List<Badge> list = this.badges;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.changeFlight.hashCode()) * 31;
        ChangeFlightDialog changeFlightDialog = this.changeFlightDialog;
        int iHashCode2 = (iHashCode + (changeFlightDialog == null ? 0 : changeFlightDialog.hashCode())) * 31;
        FlightsDetailsAndFaresError flightsDetailsAndFaresError = this.flightsDetailsAndFaresError;
        int iHashCode3 = (iHashCode2 + (flightsDetailsAndFaresError == null ? 0 : flightsDetailsAndFaresError.hashCode())) * 31;
        FlightsJourneyInformation flightsJourneyInformation = this.flightsJourneyInformation;
        int iHashCode4 = (iHashCode3 + (flightsJourneyInformation == null ? 0 : flightsJourneyInformation.hashCode())) * 31;
        FlightsJourneyPolicies flightsJourneyPolicies = this.flightsJourneyPolicies;
        int iHashCode5 = (((iHashCode4 + (flightsJourneyPolicies == null ? 0 : flightsJourneyPolicies.hashCode())) * 31) + this.journeyHighlights.hashCode()) * 31;
        List<OnViewedAnalyticsList> list2 = this.onViewedAnalyticsList;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsStandardFareFragment(badges=" + this.badges + ", changeFlight=" + this.changeFlight + ", changeFlightDialog=" + this.changeFlightDialog + ", flightsDetailsAndFaresError=" + this.flightsDetailsAndFaresError + ", flightsJourneyInformation=" + this.flightsJourneyInformation + ", flightsJourneyPolicies=" + this.flightsJourneyPolicies + ", journeyHighlights=" + this.journeyHighlights + ", onViewedAnalyticsList=" + this.onViewedAnalyticsList + ")";
    }
}
