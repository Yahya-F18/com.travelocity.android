package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityItineraryCardFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001bB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, m122960d2 = {"Lwk/m2;", "Lma/m0;", "Lwk/m2$a;", "heading", "", "Lwk/m2$b;", "itineraryCardContents", "", "__typename", "<init>", "(Lwk/m2$a;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwk/m2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/m2$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.m2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityItineraryCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ItineraryCardContent> itineraryCardContents;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: ActivityItineraryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/m2$a;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.m2$a, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public Heading(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsHeading, heading.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: ActivityItineraryCardFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwk/m2$b;", "", "", "__typename", "Lwk/q2;", "activityItineraryCardHopOnHopOffContentFragment", "Lwk/c3;", "activityItineraryCardStandardContentFragment", "Lwk/x2;", "activityItineraryCardMultiDayContentFragment", "<init>", "(Ljava/lang/String;Lwk/q2;Lwk/c3;Lwk/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lwk/q2;", "()Lwk/q2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/c3;", "()Lwk/c3;", "Lwk/x2;", "()Lwk/x2;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.m2$b, reason: from toString */
    public static final /* data */ class ItineraryCardContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivityItineraryCardHopOnHopOffContentFragment activityItineraryCardHopOnHopOffContentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ActivityItineraryCardStandardContentFragment activityItineraryCardStandardContentFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ActivityItineraryCardMultiDayContentFragment activityItineraryCardMultiDayContentFragment;

        public ItineraryCardContent(@NotNull String __typename, ActivityItineraryCardHopOnHopOffContentFragment activityItineraryCardHopOnHopOffContentFragment, ActivityItineraryCardStandardContentFragment activityItineraryCardStandardContentFragment, ActivityItineraryCardMultiDayContentFragment activityItineraryCardMultiDayContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activityItineraryCardHopOnHopOffContentFragment = activityItineraryCardHopOnHopOffContentFragment;
            this.activityItineraryCardStandardContentFragment = activityItineraryCardStandardContentFragment;
            this.activityItineraryCardMultiDayContentFragment = activityItineraryCardMultiDayContentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityItineraryCardHopOnHopOffContentFragment getActivityItineraryCardHopOnHopOffContentFragment() {
            return this.activityItineraryCardHopOnHopOffContentFragment;
        }

        /* renamed from: b, reason: from getter */
        public final ActivityItineraryCardMultiDayContentFragment getActivityItineraryCardMultiDayContentFragment() {
            return this.activityItineraryCardMultiDayContentFragment;
        }

        /* renamed from: c, reason: from getter */
        public final ActivityItineraryCardStandardContentFragment getActivityItineraryCardStandardContentFragment() {
            return this.activityItineraryCardStandardContentFragment;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItineraryCardContent)) {
                return false;
            }
            ItineraryCardContent itineraryCardContent = (ItineraryCardContent) other;
            return Intrinsics.m123810e(this.__typename, itineraryCardContent.__typename) && Intrinsics.m123810e(this.activityItineraryCardHopOnHopOffContentFragment, itineraryCardContent.activityItineraryCardHopOnHopOffContentFragment) && Intrinsics.m123810e(this.activityItineraryCardStandardContentFragment, itineraryCardContent.activityItineraryCardStandardContentFragment) && Intrinsics.m123810e(this.activityItineraryCardMultiDayContentFragment, itineraryCardContent.activityItineraryCardMultiDayContentFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivityItineraryCardHopOnHopOffContentFragment activityItineraryCardHopOnHopOffContentFragment = this.activityItineraryCardHopOnHopOffContentFragment;
            int iHashCode2 = (iHashCode + (activityItineraryCardHopOnHopOffContentFragment == null ? 0 : activityItineraryCardHopOnHopOffContentFragment.hashCode())) * 31;
            ActivityItineraryCardStandardContentFragment activityItineraryCardStandardContentFragment = this.activityItineraryCardStandardContentFragment;
            int iHashCode3 = (iHashCode2 + (activityItineraryCardStandardContentFragment == null ? 0 : activityItineraryCardStandardContentFragment.hashCode())) * 31;
            ActivityItineraryCardMultiDayContentFragment activityItineraryCardMultiDayContentFragment = this.activityItineraryCardMultiDayContentFragment;
            return iHashCode3 + (activityItineraryCardMultiDayContentFragment != null ? activityItineraryCardMultiDayContentFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ItineraryCardContent(__typename=" + this.__typename + ", activityItineraryCardHopOnHopOffContentFragment=" + this.activityItineraryCardHopOnHopOffContentFragment + ", activityItineraryCardStandardContentFragment=" + this.activityItineraryCardStandardContentFragment + ", activityItineraryCardMultiDayContentFragment=" + this.activityItineraryCardMultiDayContentFragment + ")";
        }
    }

    public ActivityItineraryCardFragment(@NotNull Heading heading, @NotNull List<ItineraryCardContent> itineraryCardContents, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(itineraryCardContents, "itineraryCardContents");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.heading = heading;
        this.itineraryCardContents = itineraryCardContents;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: b */
    public final List<ItineraryCardContent> m251521b() {
        return this.itineraryCardContents;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityItineraryCardFragment)) {
            return false;
        }
        ActivityItineraryCardFragment activityItineraryCardFragment = (ActivityItineraryCardFragment) other;
        return Intrinsics.m123810e(this.heading, activityItineraryCardFragment.heading) && Intrinsics.m123810e(this.itineraryCardContents, activityItineraryCardFragment.itineraryCardContents) && Intrinsics.m123810e(this.__typename, activityItineraryCardFragment.__typename);
    }

    public int hashCode() {
        return (((this.heading.hashCode() * 31) + this.itineraryCardContents.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityItineraryCardFragment(heading=" + this.heading + ", itineraryCardContents=" + this.itineraryCardContents + ", __typename=" + this.__typename + ")";
    }
}
