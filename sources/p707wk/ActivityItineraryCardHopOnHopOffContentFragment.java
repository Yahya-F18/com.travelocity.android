package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsTextIconsList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardTextContentFragment;
import uk.ActivityCardTextListContentFragment;

/* compiled from: ActivityItineraryCardHopOnHopOffContentFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001d \u001b'+BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001b\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\"\u0010\u0012¨\u0006/"}, m122960d2 = {"Lwk/q2;", "Lma/m0;", "", "Lwk/q2$e;", "stops", "Lwk/q2$b;", "features", "Lwk/q2$d;", "schedule", "Lwk/q2$c;", "pointsOfInterest", "Lwk/q2$a;", "expando", "", "__typename", "<init>", "(Ljava/util/List;Lwk/q2$b;Lwk/q2$d;Lwk/q2$c;Lwk/q2$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "e", "()Ljava/util/List;", "Lwk/q2$b;", "b", "()Lwk/q2$b;", PhoneLaunchActivity.TAG, "Lwk/q2$d;", "()Lwk/q2$d;", "g", "Lwk/q2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/q2$c;", "h", "Lwk/q2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/q2$a;", "i", "Ljava/lang/String;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.q2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityItineraryCardHopOnHopOffContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Stop> stops;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Features features;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Schedule schedule;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PointsOfInterest pointsOfInterest;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Expando expando;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: ActivityItineraryCardHopOnHopOffContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q2$a;", "", "", "__typename", "Lge/i3;", "egdsExpandoListItemFragment", "<init>", "(Ljava/lang/String;Lge/i3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i3;", "()Lge/i3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q2$a, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsExpandoListItemFragment egdsExpandoListItemFragment;

        public Expando(@NotNull String __typename, EgdsExpandoListItemFragment egdsExpandoListItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsExpandoListItemFragment = egdsExpandoListItemFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsExpandoListItemFragment getEgdsExpandoListItemFragment() {
            return this.egdsExpandoListItemFragment;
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
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.__typename, expando.__typename) && Intrinsics.m123810e(this.egdsExpandoListItemFragment, expando.egdsExpandoListItemFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsExpandoListItemFragment egdsExpandoListItemFragment = this.egdsExpandoListItemFragment;
            return iHashCode + (egdsExpandoListItemFragment == null ? 0 : egdsExpandoListItemFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Expando(__typename=" + this.__typename + ", egdsExpandoListItemFragment=" + this.egdsExpandoListItemFragment + ")";
        }
    }

    /* compiled from: ActivityItineraryCardHopOnHopOffContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q2$b;", "", "", "__typename", "Lge/y9;", "egdsTextIconsList", "<init>", "(Ljava/lang/String;Lge/y9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y9;", "()Lge/y9;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q2$b, reason: from toString */
    public static final /* data */ class Features {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextIconsList egdsTextIconsList;

        public Features(@NotNull String __typename, @NotNull EgdsTextIconsList egdsTextIconsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextIconsList, "egdsTextIconsList");
            this.__typename = __typename;
            this.egdsTextIconsList = egdsTextIconsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextIconsList getEgdsTextIconsList() {
            return this.egdsTextIconsList;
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
            if (!(other instanceof Features)) {
                return false;
            }
            Features features = (Features) other;
            return Intrinsics.m123810e(this.__typename, features.__typename) && Intrinsics.m123810e(this.egdsTextIconsList, features.egdsTextIconsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextIconsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Features(__typename=" + this.__typename + ", egdsTextIconsList=" + this.egdsTextIconsList + ")";
        }
    }

    /* compiled from: ActivityItineraryCardHopOnHopOffContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q2$c;", "", "", "__typename", "Luk/c0;", "activityCardTextListContentFragment", "<init>", "(Ljava/lang/String;Luk/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luk/c0;", "()Luk/c0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q2$c, reason: from toString */
    public static final /* data */ class PointsOfInterest {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityCardTextListContentFragment activityCardTextListContentFragment;

        public PointsOfInterest(@NotNull String __typename, @NotNull ActivityCardTextListContentFragment activityCardTextListContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityCardTextListContentFragment, "activityCardTextListContentFragment");
            this.__typename = __typename;
            this.activityCardTextListContentFragment = activityCardTextListContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityCardTextListContentFragment getActivityCardTextListContentFragment() {
            return this.activityCardTextListContentFragment;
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
            if (!(other instanceof PointsOfInterest)) {
                return false;
            }
            PointsOfInterest pointsOfInterest = (PointsOfInterest) other;
            return Intrinsics.m123810e(this.__typename, pointsOfInterest.__typename) && Intrinsics.m123810e(this.activityCardTextListContentFragment, pointsOfInterest.activityCardTextListContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityCardTextListContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PointsOfInterest(__typename=" + this.__typename + ", activityCardTextListContentFragment=" + this.activityCardTextListContentFragment + ")";
        }
    }

    /* compiled from: ActivityItineraryCardHopOnHopOffContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q2$d;", "", "", "__typename", "Luk/x;", "activityCardTextContentFragment", "<init>", "(Ljava/lang/String;Luk/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luk/x;", "()Luk/x;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q2$d, reason: from toString */
    public static final /* data */ class Schedule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityCardTextContentFragment activityCardTextContentFragment;

        public Schedule(@NotNull String __typename, @NotNull ActivityCardTextContentFragment activityCardTextContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityCardTextContentFragment, "activityCardTextContentFragment");
            this.__typename = __typename;
            this.activityCardTextContentFragment = activityCardTextContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityCardTextContentFragment getActivityCardTextContentFragment() {
            return this.activityCardTextContentFragment;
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
            if (!(other instanceof Schedule)) {
                return false;
            }
            Schedule schedule = (Schedule) other;
            return Intrinsics.m123810e(this.__typename, schedule.__typename) && Intrinsics.m123810e(this.activityCardTextContentFragment, schedule.activityCardTextContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityCardTextContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Schedule(__typename=" + this.__typename + ", activityCardTextContentFragment=" + this.activityCardTextContentFragment + ")";
        }
    }

    /* compiled from: ActivityItineraryCardHopOnHopOffContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q2$e;", "", "", "__typename", "Lwk/h3;", "activityItineraryStopLocationContentFragment", "<init>", "(Ljava/lang/String;Lwk/h3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/h3;", "()Lwk/h3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q2$e, reason: from toString */
    public static final /* data */ class Stop {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityItineraryStopLocationContentFragment activityItineraryStopLocationContentFragment;

        public Stop(@NotNull String __typename, @NotNull ActivityItineraryStopLocationContentFragment activityItineraryStopLocationContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityItineraryStopLocationContentFragment, "activityItineraryStopLocationContentFragment");
            this.__typename = __typename;
            this.activityItineraryStopLocationContentFragment = activityItineraryStopLocationContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityItineraryStopLocationContentFragment getActivityItineraryStopLocationContentFragment() {
            return this.activityItineraryStopLocationContentFragment;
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
            if (!(other instanceof Stop)) {
                return false;
            }
            Stop stop = (Stop) other;
            return Intrinsics.m123810e(this.__typename, stop.__typename) && Intrinsics.m123810e(this.activityItineraryStopLocationContentFragment, stop.activityItineraryStopLocationContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityItineraryStopLocationContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Stop(__typename=" + this.__typename + ", activityItineraryStopLocationContentFragment=" + this.activityItineraryStopLocationContentFragment + ")";
        }
    }

    public ActivityItineraryCardHopOnHopOffContentFragment(@NotNull List<Stop> stops, Features features, Schedule schedule, PointsOfInterest pointsOfInterest, Expando expando, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.stops = stops;
        this.features = features;
        this.schedule = schedule;
        this.pointsOfInterest = pointsOfInterest;
        this.expando = expando;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Expando getExpando() {
        return this.expando;
    }

    /* renamed from: b, reason: from getter */
    public final Features getFeatures() {
        return this.features;
    }

    /* renamed from: c, reason: from getter */
    public final PointsOfInterest getPointsOfInterest() {
        return this.pointsOfInterest;
    }

    /* renamed from: d, reason: from getter */
    public final Schedule getSchedule() {
        return this.schedule;
    }

    @NotNull
    /* renamed from: e */
    public final List<Stop> m251774e() {
        return this.stops;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityItineraryCardHopOnHopOffContentFragment)) {
            return false;
        }
        ActivityItineraryCardHopOnHopOffContentFragment activityItineraryCardHopOnHopOffContentFragment = (ActivityItineraryCardHopOnHopOffContentFragment) other;
        return Intrinsics.m123810e(this.stops, activityItineraryCardHopOnHopOffContentFragment.stops) && Intrinsics.m123810e(this.features, activityItineraryCardHopOnHopOffContentFragment.features) && Intrinsics.m123810e(this.schedule, activityItineraryCardHopOnHopOffContentFragment.schedule) && Intrinsics.m123810e(this.pointsOfInterest, activityItineraryCardHopOnHopOffContentFragment.pointsOfInterest) && Intrinsics.m123810e(this.expando, activityItineraryCardHopOnHopOffContentFragment.expando) && Intrinsics.m123810e(this.__typename, activityItineraryCardHopOnHopOffContentFragment.__typename);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.stops.hashCode() * 31;
        Features features = this.features;
        int iHashCode2 = (iHashCode + (features == null ? 0 : features.hashCode())) * 31;
        Schedule schedule = this.schedule;
        int iHashCode3 = (iHashCode2 + (schedule == null ? 0 : schedule.hashCode())) * 31;
        PointsOfInterest pointsOfInterest = this.pointsOfInterest;
        int iHashCode4 = (iHashCode3 + (pointsOfInterest == null ? 0 : pointsOfInterest.hashCode())) * 31;
        Expando expando = this.expando;
        return ((iHashCode4 + (expando != null ? expando.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityItineraryCardHopOnHopOffContentFragment(stops=" + this.stops + ", features=" + this.features + ", schedule=" + this.schedule + ", pointsOfInterest=" + this.pointsOfInterest + ", expando=" + this.expando + ", __typename=" + this.__typename + ")";
    }
}
