package p707wk;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsCarousel;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import ge.EgdsText;
import ge.EgdsTextWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import uk.ActivityPriceDisplayFragment;

/* compiled from: ActivityTileFragment.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\b\u0087\b\u0018\u00002\u00020\u0001:\u0014B8J5H3)<LM&1(ENO.+?PBw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b)\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b&\u0010>R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b3\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b<\u0010DR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b?\u0010GR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K¨\u0006Q"}, m122960d2 = {"Lwk/q8;", "Lma/m0;", "", "id", "Lwk/q8$m;", "primary", "Lwk/q8$j;", "imageCarousel", "Lwk/q8$c;", "cardBadges", "Lwk/q8$a;", "activityDuration", "Lwk/q8$o;", "reviewSummary", "Lwk/q8$h;", "features", "Lwk/q8$e;", "detailsLink", "Lwk/q8$k;", "leadTicketPrice", "Lwk/q8$s;", "tripUpdateButtons", "Lwk/q8$t;", "tripUpdateButtonsAction", "Lwk/q8$d;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lwk/q8$m;Lwk/q8$j;Lwk/q8$c;Lwk/q8$a;Lwk/q8$o;Lwk/q8$h;Lwk/q8$e;Lwk/q8$k;Lwk/q8$s;Lwk/q8$t;Lwk/q8$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lwk/q8$m;", "i", "()Lwk/q8$m;", "Lwk/q8$j;", "g", "()Lwk/q8$j;", "Lwk/q8$c;", "b", "()Lwk/q8$c;", "h", "Lwk/q8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/q8$a;", "Lwk/q8$o;", "j", "()Lwk/q8$o;", "Lwk/q8$h;", "()Lwk/q8$h;", "k", "Lwk/q8$e;", "()Lwk/q8$e;", "l", "Lwk/q8$k;", "()Lwk/q8$k;", "m", "Lwk/q8$s;", "()Lwk/q8$s;", "n", "Lwk/q8$t;", "()Lwk/q8$t;", "o", "Lwk/q8$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/q8$d;", "s", "t", "p", "q", "r", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.q8, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityTileFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primary primary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ImageCarousel imageCarousel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CardBadges cardBadges;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ActivityDuration activityDuration;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ReviewSummary reviewSummary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Features features;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final DetailsLink detailsLink;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final LeadTicketPrice leadTicketPrice;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripUpdateButtons tripUpdateButtons;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TripUpdateButtonsAction tripUpdateButtonsAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$a;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$a, reason: from toString */
    public static final /* data */ class ActivityDuration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public ActivityDuration(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof ActivityDuration)) {
                return false;
            }
            ActivityDuration activityDuration = (ActivityDuration) other;
            return Intrinsics.m123810e(this.__typename, activityDuration.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, activityDuration.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityDuration(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$b;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$b, reason: from toString */
    public static final /* data */ class AverageScorePhrasePart {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public AverageScorePhrasePart(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof AverageScorePhrasePart)) {
                return false;
            }
            AverageScorePhrasePart averageScorePhrasePart = (AverageScorePhrasePart) other;
            return Intrinsics.m123810e(this.__typename, averageScorePhrasePart.__typename) && Intrinsics.m123810e(this.egdsStylizedText, averageScorePhrasePart.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "AverageScorePhrasePart(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$c;", "", "", "__typename", "Lwk/z;", "activityCardBadgesFragment", "<init>", "(Ljava/lang/String;Lwk/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/z;", "()Lwk/z;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$c, reason: from toString */
    public static final /* data */ class CardBadges {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityCardBadgesFragment activityCardBadgesFragment;

        public CardBadges(@NotNull String __typename, @NotNull ActivityCardBadgesFragment activityCardBadgesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityCardBadgesFragment, "activityCardBadgesFragment");
            this.__typename = __typename;
            this.activityCardBadgesFragment = activityCardBadgesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityCardBadgesFragment getActivityCardBadgesFragment() {
            return this.activityCardBadgesFragment;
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
            if (!(other instanceof CardBadges)) {
                return false;
            }
            CardBadges cardBadges = (CardBadges) other;
            return Intrinsics.m123810e(this.__typename, cardBadges.__typename) && Intrinsics.m123810e(this.activityCardBadgesFragment, cardBadges.activityCardBadgesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityCardBadgesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardBadges(__typename=" + this.__typename + ", activityCardBadgesFragment=" + this.activityCardBadgesFragment + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$d, reason: from toString */
    public static final /* data */ class ClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$e;", "", "", "__typename", "Lwk/k;", "activityAnchoredMessageFragment", "<init>", "(Ljava/lang/String;Lwk/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/k;", "()Lwk/k;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$e, reason: from toString */
    public static final /* data */ class DetailsLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityAnchoredMessageFragment activityAnchoredMessageFragment;

        public DetailsLink(@NotNull String __typename, @NotNull ActivityAnchoredMessageFragment activityAnchoredMessageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityAnchoredMessageFragment, "activityAnchoredMessageFragment");
            this.__typename = __typename;
            this.activityAnchoredMessageFragment = activityAnchoredMessageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityAnchoredMessageFragment getActivityAnchoredMessageFragment() {
            return this.activityAnchoredMessageFragment;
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
            if (!(other instanceof DetailsLink)) {
                return false;
            }
            DetailsLink detailsLink = (DetailsLink) other;
            return Intrinsics.m123810e(this.__typename, detailsLink.__typename) && Intrinsics.m123810e(this.activityAnchoredMessageFragment, detailsLink.activityAnchoredMessageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityAnchoredMessageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsLink(__typename=" + this.__typename + ", activityAnchoredMessageFragment=" + this.activityAnchoredMessageFragment + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$f;", "", "", "__typename", "Lwk/v0;", "activityDisclaimerDialogObject", "<init>", "(Ljava/lang/String;Lwk/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/v0;", "()Lwk/v0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$f, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityDisclaimerDialogObject activityDisclaimerDialogObject;

        public Disclaimer(@NotNull String __typename, @NotNull ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityDisclaimerDialogObject, "activityDisclaimerDialogObject");
            this.__typename = __typename;
            this.activityDisclaimerDialogObject = activityDisclaimerDialogObject;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityDisclaimerDialogObject getActivityDisclaimerDialogObject() {
            return this.activityDisclaimerDialogObject;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.activityDisclaimerDialogObject, disclaimer.activityDisclaimerDialogObject);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityDisclaimerDialogObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", activityDisclaimerDialogObject=" + this.activityDisclaimerDialogObject + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$g;", "", "", "__typename", "Lge/e9;", "egdsText", "<init>", "(Ljava/lang/String;Lge/e9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/e9;", "()Lge/e9;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$g, reason: from toString */
    public static final /* data */ class EnhancedCleaningFeature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsText egdsText;

        public EnhancedCleaningFeature(@NotNull String __typename, @NotNull EgdsText egdsText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsText, "egdsText");
            this.__typename = __typename;
            this.egdsText = egdsText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsText getEgdsText() {
            return this.egdsText;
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
            if (!(other instanceof EnhancedCleaningFeature)) {
                return false;
            }
            EnhancedCleaningFeature enhancedCleaningFeature = (EnhancedCleaningFeature) other;
            return Intrinsics.m123810e(this.__typename, enhancedCleaningFeature.__typename) && Intrinsics.m123810e(this.egdsText, enhancedCleaningFeature.egdsText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsText.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnhancedCleaningFeature(__typename=" + this.__typename + ", egdsText=" + this.egdsText + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, m122960d2 = {"Lwk/q8$h;", "", "", "Lwk/q8$q;", "selectedOfferDetails", "Lwk/q8$g;", "enhancedCleaningFeature", "Lwk/q8$i;", "freeCancellationFeature", "Lwk/q8$l;", "pinnedTopBottom", "<init>", "(Ljava/util/List;Lwk/q8$g;Lwk/q8$i;Lwk/q8$l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Lwk/q8$g;", "()Lwk/q8$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/q8$i;", "()Lwk/q8$i;", "Lwk/q8$l;", "()Lwk/q8$l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$h, reason: from toString */
    public static final /* data */ class Features {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<SelectedOfferDetail> selectedOfferDetails;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EnhancedCleaningFeature enhancedCleaningFeature;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FreeCancellationFeature freeCancellationFeature;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PinnedTopBottom pinnedTopBottom;

        public Features(List<SelectedOfferDetail> list, EnhancedCleaningFeature enhancedCleaningFeature, FreeCancellationFeature freeCancellationFeature, PinnedTopBottom pinnedTopBottom) {
            this.selectedOfferDetails = list;
            this.enhancedCleaningFeature = enhancedCleaningFeature;
            this.freeCancellationFeature = freeCancellationFeature;
            this.pinnedTopBottom = pinnedTopBottom;
        }

        /* renamed from: a, reason: from getter */
        public final EnhancedCleaningFeature getEnhancedCleaningFeature() {
            return this.enhancedCleaningFeature;
        }

        /* renamed from: b, reason: from getter */
        public final FreeCancellationFeature getFreeCancellationFeature() {
            return this.freeCancellationFeature;
        }

        /* renamed from: c, reason: from getter */
        public final PinnedTopBottom getPinnedTopBottom() {
            return this.pinnedTopBottom;
        }

        /* renamed from: d */
        public final List<SelectedOfferDetail> m251825d() {
            return this.selectedOfferDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Features)) {
                return false;
            }
            Features features = (Features) other;
            return Intrinsics.m123810e(this.selectedOfferDetails, features.selectedOfferDetails) && Intrinsics.m123810e(this.enhancedCleaningFeature, features.enhancedCleaningFeature) && Intrinsics.m123810e(this.freeCancellationFeature, features.freeCancellationFeature) && Intrinsics.m123810e(this.pinnedTopBottom, features.pinnedTopBottom);
        }

        public int hashCode() {
            List<SelectedOfferDetail> list = this.selectedOfferDetails;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            EnhancedCleaningFeature enhancedCleaningFeature = this.enhancedCleaningFeature;
            int iHashCode2 = (iHashCode + (enhancedCleaningFeature == null ? 0 : enhancedCleaningFeature.hashCode())) * 31;
            FreeCancellationFeature freeCancellationFeature = this.freeCancellationFeature;
            int iHashCode3 = (iHashCode2 + (freeCancellationFeature == null ? 0 : freeCancellationFeature.hashCode())) * 31;
            PinnedTopBottom pinnedTopBottom = this.pinnedTopBottom;
            return iHashCode3 + (pinnedTopBottom != null ? pinnedTopBottom.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Features(selectedOfferDetails=" + this.selectedOfferDetails + ", enhancedCleaningFeature=" + this.enhancedCleaningFeature + ", freeCancellationFeature=" + this.freeCancellationFeature + ", pinnedTopBottom=" + this.pinnedTopBottom + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$i;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$i, reason: from toString */
    public static final /* data */ class FreeCancellationFeature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public FreeCancellationFeature(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof FreeCancellationFeature)) {
                return false;
            }
            FreeCancellationFeature freeCancellationFeature = (FreeCancellationFeature) other;
            return Intrinsics.m123810e(this.__typename, freeCancellationFeature.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, freeCancellationFeature.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "FreeCancellationFeature(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$j;", "", "", "__typename", "Lge/z1;", "egdsCarousel", "<init>", "(Ljava/lang/String;Lge/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z1;", "()Lge/z1;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$j, reason: from toString */
    public static final /* data */ class ImageCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCarousel egdsCarousel;

        public ImageCarousel(@NotNull String __typename, @NotNull EgdsCarousel egdsCarousel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCarousel, "egdsCarousel");
            this.__typename = __typename;
            this.egdsCarousel = egdsCarousel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCarousel getEgdsCarousel() {
            return this.egdsCarousel;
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
            if (!(other instanceof ImageCarousel)) {
                return false;
            }
            ImageCarousel imageCarousel = (ImageCarousel) other;
            return Intrinsics.m123810e(this.__typename, imageCarousel.__typename) && Intrinsics.m123810e(this.egdsCarousel, imageCarousel.egdsCarousel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageCarousel(__typename=" + this.__typename + ", egdsCarousel=" + this.egdsCarousel + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$k;", "", "", "__typename", "Luk/i0;", "activityPriceDisplayFragment", "<init>", "(Ljava/lang/String;Luk/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luk/i0;", "()Luk/i0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$k, reason: from toString */
    public static final /* data */ class LeadTicketPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityPriceDisplayFragment activityPriceDisplayFragment;

        public LeadTicketPrice(@NotNull String __typename, @NotNull ActivityPriceDisplayFragment activityPriceDisplayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityPriceDisplayFragment, "activityPriceDisplayFragment");
            this.__typename = __typename;
            this.activityPriceDisplayFragment = activityPriceDisplayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityPriceDisplayFragment getActivityPriceDisplayFragment() {
            return this.activityPriceDisplayFragment;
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
            if (!(other instanceof LeadTicketPrice)) {
                return false;
            }
            LeadTicketPrice leadTicketPrice = (LeadTicketPrice) other;
            return Intrinsics.m123810e(this.__typename, leadTicketPrice.__typename) && Intrinsics.m123810e(this.activityPriceDisplayFragment, leadTicketPrice.activityPriceDisplayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityPriceDisplayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeadTicketPrice(__typename=" + this.__typename + ", activityPriceDisplayFragment=" + this.activityPriceDisplayFragment + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwk/q8$l;", "", "Lwk/q8$r;", "tileTop", "<init>", "(Lwk/q8$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwk/q8$r;", "()Lwk/q8$r;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$l, reason: from toString */
    public static final /* data */ class PinnedTopBottom {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final TileTop tileTop;

        public PinnedTopBottom(TileTop tileTop) {
            this.tileTop = tileTop;
        }

        /* renamed from: a, reason: from getter */
        public final TileTop getTileTop() {
            return this.tileTop;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PinnedTopBottom) && Intrinsics.m123810e(this.tileTop, ((PinnedTopBottom) other).tileTop);
        }

        public int hashCode() {
            TileTop tileTop = this.tileTop;
            if (tileTop == null) {
                return 0;
            }
            return tileTop.hashCode();
        }

        @NotNull
        public String toString() {
            return "PinnedTopBottom(tileTop=" + this.tileTop + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$m;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$m, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        public Primary(@NotNull String __typename, EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.egdsHeading, primary.egdsHeading);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            return iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode());
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$n;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$n, reason: from toString */
    public static final /* data */ class ReviewRatingBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStandardBadge egdsStandardBadge;

        public ReviewRatingBadge(@NotNull String __typename, EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof ReviewRatingBadge)) {
                return false;
            }
            ReviewRatingBadge reviewRatingBadge = (ReviewRatingBadge) other;
            return Intrinsics.m123810e(this.__typename, reviewRatingBadge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, reviewRatingBadge.egdsStandardBadge);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStandardBadge egdsStandardBadge = this.egdsStandardBadge;
            return iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode());
        }

        @NotNull
        public String toString() {
            return "ReviewRatingBadge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010%\u0012\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010\u0010¨\u0006("}, m122960d2 = {"Lwk/q8$o;", "", "", "Lwk/q8$b;", "averageScorePhraseParts", "Lwk/q8$f;", "disclaimer", "Lwk/q8$n;", "reviewRatingBadge", "Lwk/q8$p;", "reviewSuperlative", "", "reviewCountMessage", "<init>", "(Ljava/util/List;Lwk/q8$f;Lwk/q8$n;Lwk/q8$p;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lwk/q8$f;", "()Lwk/q8$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/q8$n;", "d", "()Lwk/q8$n;", "Lwk/q8$p;", "e", "()Lwk/q8$p;", "Ljava/lang/String;", "getReviewCountMessage$annotations", "()V", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$o, reason: from toString */
    public static final /* data */ class ReviewSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<AverageScorePhrasePart> averageScorePhraseParts;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Disclaimer disclaimer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ReviewRatingBadge reviewRatingBadge;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ReviewSuperlative reviewSuperlative;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String reviewCountMessage;

        public ReviewSummary(List<AverageScorePhrasePart> list, Disclaimer disclaimer, ReviewRatingBadge reviewRatingBadge, ReviewSuperlative reviewSuperlative, String str) {
            this.averageScorePhraseParts = list;
            this.disclaimer = disclaimer;
            this.reviewRatingBadge = reviewRatingBadge;
            this.reviewSuperlative = reviewSuperlative;
            this.reviewCountMessage = str;
        }

        /* renamed from: a */
        public final List<AverageScorePhrasePart> m251837a() {
            return this.averageScorePhraseParts;
        }

        /* renamed from: b, reason: from getter */
        public final Disclaimer getDisclaimer() {
            return this.disclaimer;
        }

        /* renamed from: c, reason: from getter */
        public final String getReviewCountMessage() {
            return this.reviewCountMessage;
        }

        /* renamed from: d, reason: from getter */
        public final ReviewRatingBadge getReviewRatingBadge() {
            return this.reviewRatingBadge;
        }

        /* renamed from: e, reason: from getter */
        public final ReviewSuperlative getReviewSuperlative() {
            return this.reviewSuperlative;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewSummary)) {
                return false;
            }
            ReviewSummary reviewSummary = (ReviewSummary) other;
            return Intrinsics.m123810e(this.averageScorePhraseParts, reviewSummary.averageScorePhraseParts) && Intrinsics.m123810e(this.disclaimer, reviewSummary.disclaimer) && Intrinsics.m123810e(this.reviewRatingBadge, reviewSummary.reviewRatingBadge) && Intrinsics.m123810e(this.reviewSuperlative, reviewSummary.reviewSuperlative) && Intrinsics.m123810e(this.reviewCountMessage, reviewSummary.reviewCountMessage);
        }

        public int hashCode() {
            List<AverageScorePhrasePart> list = this.averageScorePhraseParts;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Disclaimer disclaimer = this.disclaimer;
            int iHashCode2 = (iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode())) * 31;
            ReviewRatingBadge reviewRatingBadge = this.reviewRatingBadge;
            int iHashCode3 = (iHashCode2 + (reviewRatingBadge == null ? 0 : reviewRatingBadge.hashCode())) * 31;
            ReviewSuperlative reviewSuperlative = this.reviewSuperlative;
            int iHashCode4 = (iHashCode3 + (reviewSuperlative == null ? 0 : reviewSuperlative.hashCode())) * 31;
            String str = this.reviewCountMessage;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReviewSummary(averageScorePhraseParts=" + this.averageScorePhraseParts + ", disclaimer=" + this.disclaimer + ", reviewRatingBadge=" + this.reviewRatingBadge + ", reviewSuperlative=" + this.reviewSuperlative + ", reviewCountMessage=" + this.reviewCountMessage + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$p;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$p, reason: from toString */
    public static final /* data */ class ReviewSuperlative {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public ReviewSuperlative(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof ReviewSuperlative)) {
                return false;
            }
            ReviewSuperlative reviewSuperlative = (ReviewSuperlative) other;
            return Intrinsics.m123810e(this.__typename, reviewSuperlative.__typename) && Intrinsics.m123810e(this.egdsStylizedText, reviewSuperlative.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewSuperlative(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$q;", "", "", "__typename", "Lge/l4;", "egdsIconText", "<init>", "(Ljava/lang/String;Lge/l4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/l4;", "()Lge/l4;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$q, reason: from toString */
    public static final /* data */ class SelectedOfferDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsIconText egdsIconText;

        public SelectedOfferDetail(@NotNull String __typename, EgdsIconText egdsIconText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsIconText = egdsIconText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsIconText getEgdsIconText() {
            return this.egdsIconText;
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
            if (!(other instanceof SelectedOfferDetail)) {
                return false;
            }
            SelectedOfferDetail selectedOfferDetail = (SelectedOfferDetail) other;
            return Intrinsics.m123810e(this.__typename, selectedOfferDetail.__typename) && Intrinsics.m123810e(this.egdsIconText, selectedOfferDetail.egdsIconText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsIconText egdsIconText = this.egdsIconText;
            return iHashCode + (egdsIconText == null ? 0 : egdsIconText.hashCode());
        }

        @NotNull
        public String toString() {
            return "SelectedOfferDetail(__typename=" + this.__typename + ", egdsIconText=" + this.egdsIconText + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$r;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$r, reason: from toString */
    public static final /* data */ class TileTop {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public TileTop(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof TileTop)) {
                return false;
            }
            TileTop tileTop = (TileTop) other;
            return Intrinsics.m123810e(this.__typename, tileTop.__typename) && Intrinsics.m123810e(this.icon, tileTop.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "TileTop(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$s;", "", "", "__typename", "Lwk/mc;", "tripUpdateButtonsFragment", "<init>", "(Ljava/lang/String;Lwk/mc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/mc;", "()Lwk/mc;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$s, reason: from toString */
    public static final /* data */ class TripUpdateButtons {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripUpdateButtonsFragment tripUpdateButtonsFragment;

        public TripUpdateButtons(@NotNull String __typename, @NotNull TripUpdateButtonsFragment tripUpdateButtonsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripUpdateButtonsFragment, "tripUpdateButtonsFragment");
            this.__typename = __typename;
            this.tripUpdateButtonsFragment = tripUpdateButtonsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripUpdateButtonsFragment getTripUpdateButtonsFragment() {
            return this.tripUpdateButtonsFragment;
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
            if (!(other instanceof TripUpdateButtons)) {
                return false;
            }
            TripUpdateButtons tripUpdateButtons = (TripUpdateButtons) other;
            return Intrinsics.m123810e(this.__typename, tripUpdateButtons.__typename) && Intrinsics.m123810e(this.tripUpdateButtonsFragment, tripUpdateButtons.tripUpdateButtonsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripUpdateButtonsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripUpdateButtons(__typename=" + this.__typename + ", tripUpdateButtonsFragment=" + this.tripUpdateButtonsFragment + ")";
        }
    }

    /* compiled from: ActivityTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/q8$t;", "", "", "__typename", "Lwk/y5;", "activityOpenXsellOffersModalAction", "<init>", "(Ljava/lang/String;Lwk/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/y5;", "()Lwk/y5;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.q8$t, reason: from toString */
    public static final /* data */ class TripUpdateButtonsAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityOpenXsellOffersModalAction activityOpenXsellOffersModalAction;

        public TripUpdateButtonsAction(@NotNull String __typename, @NotNull ActivityOpenXsellOffersModalAction activityOpenXsellOffersModalAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityOpenXsellOffersModalAction, "activityOpenXsellOffersModalAction");
            this.__typename = __typename;
            this.activityOpenXsellOffersModalAction = activityOpenXsellOffersModalAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityOpenXsellOffersModalAction getActivityOpenXsellOffersModalAction() {
            return this.activityOpenXsellOffersModalAction;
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
            if (!(other instanceof TripUpdateButtonsAction)) {
                return false;
            }
            TripUpdateButtonsAction tripUpdateButtonsAction = (TripUpdateButtonsAction) other;
            return Intrinsics.m123810e(this.__typename, tripUpdateButtonsAction.__typename) && Intrinsics.m123810e(this.activityOpenXsellOffersModalAction, tripUpdateButtonsAction.activityOpenXsellOffersModalAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityOpenXsellOffersModalAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripUpdateButtonsAction(__typename=" + this.__typename + ", activityOpenXsellOffersModalAction=" + this.activityOpenXsellOffersModalAction + ")";
        }
    }

    public ActivityTileFragment(@NotNull String id4, @NotNull Primary primary, ImageCarousel imageCarousel, CardBadges cardBadges, ActivityDuration activityDuration, ReviewSummary reviewSummary, @NotNull Features features, DetailsLink detailsLink, @NotNull LeadTicketPrice leadTicketPrice, TripUpdateButtons tripUpdateButtons, TripUpdateButtonsAction tripUpdateButtonsAction, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(leadTicketPrice, "leadTicketPrice");
        this.id = id4;
        this.primary = primary;
        this.imageCarousel = imageCarousel;
        this.cardBadges = cardBadges;
        this.activityDuration = activityDuration;
        this.reviewSummary = reviewSummary;
        this.features = features;
        this.detailsLink = detailsLink;
        this.leadTicketPrice = leadTicketPrice;
        this.tripUpdateButtons = tripUpdateButtons;
        this.tripUpdateButtonsAction = tripUpdateButtonsAction;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityDuration getActivityDuration() {
        return this.activityDuration;
    }

    /* renamed from: b, reason: from getter */
    public final CardBadges getCardBadges() {
        return this.cardBadges;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final DetailsLink getDetailsLink() {
        return this.detailsLink;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Features getFeatures() {
        return this.features;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityTileFragment)) {
            return false;
        }
        ActivityTileFragment activityTileFragment = (ActivityTileFragment) other;
        return Intrinsics.m123810e(this.id, activityTileFragment.id) && Intrinsics.m123810e(this.primary, activityTileFragment.primary) && Intrinsics.m123810e(this.imageCarousel, activityTileFragment.imageCarousel) && Intrinsics.m123810e(this.cardBadges, activityTileFragment.cardBadges) && Intrinsics.m123810e(this.activityDuration, activityTileFragment.activityDuration) && Intrinsics.m123810e(this.reviewSummary, activityTileFragment.reviewSummary) && Intrinsics.m123810e(this.features, activityTileFragment.features) && Intrinsics.m123810e(this.detailsLink, activityTileFragment.detailsLink) && Intrinsics.m123810e(this.leadTicketPrice, activityTileFragment.leadTicketPrice) && Intrinsics.m123810e(this.tripUpdateButtons, activityTileFragment.tripUpdateButtons) && Intrinsics.m123810e(this.tripUpdateButtonsAction, activityTileFragment.tripUpdateButtonsAction) && Intrinsics.m123810e(this.clientSideAnalytics, activityTileFragment.clientSideAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: g, reason: from getter */
    public final ImageCarousel getImageCarousel() {
        return this.imageCarousel;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final LeadTicketPrice getLeadTicketPrice() {
        return this.leadTicketPrice;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.primary.hashCode()) * 31;
        ImageCarousel imageCarousel = this.imageCarousel;
        int iHashCode2 = (iHashCode + (imageCarousel == null ? 0 : imageCarousel.hashCode())) * 31;
        CardBadges cardBadges = this.cardBadges;
        int iHashCode3 = (iHashCode2 + (cardBadges == null ? 0 : cardBadges.hashCode())) * 31;
        ActivityDuration activityDuration = this.activityDuration;
        int iHashCode4 = (iHashCode3 + (activityDuration == null ? 0 : activityDuration.hashCode())) * 31;
        ReviewSummary reviewSummary = this.reviewSummary;
        int iHashCode5 = (((iHashCode4 + (reviewSummary == null ? 0 : reviewSummary.hashCode())) * 31) + this.features.hashCode()) * 31;
        DetailsLink detailsLink = this.detailsLink;
        int iHashCode6 = (((iHashCode5 + (detailsLink == null ? 0 : detailsLink.hashCode())) * 31) + this.leadTicketPrice.hashCode()) * 31;
        TripUpdateButtons tripUpdateButtons = this.tripUpdateButtons;
        int iHashCode7 = (iHashCode6 + (tripUpdateButtons == null ? 0 : tripUpdateButtons.hashCode())) * 31;
        TripUpdateButtonsAction tripUpdateButtonsAction = this.tripUpdateButtonsAction;
        int iHashCode8 = (iHashCode7 + (tripUpdateButtonsAction == null ? 0 : tripUpdateButtonsAction.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode8 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Primary getPrimary() {
        return this.primary;
    }

    /* renamed from: j, reason: from getter */
    public final ReviewSummary getReviewSummary() {
        return this.reviewSummary;
    }

    /* renamed from: k, reason: from getter */
    public final TripUpdateButtons getTripUpdateButtons() {
        return this.tripUpdateButtons;
    }

    /* renamed from: l, reason: from getter */
    public final TripUpdateButtonsAction getTripUpdateButtonsAction() {
        return this.tripUpdateButtonsAction;
    }

    @NotNull
    public String toString() {
        return "ActivityTileFragment(id=" + this.id + ", primary=" + this.primary + ", imageCarousel=" + this.imageCarousel + ", cardBadges=" + this.cardBadges + ", activityDuration=" + this.activityDuration + ", reviewSummary=" + this.reviewSummary + ", features=" + this.features + ", detailsLink=" + this.detailsLink + ", leadTicketPrice=" + this.leadTicketPrice + ", tripUpdateButtons=" + this.tripUpdateButtons + ", tripUpdateButtonsAction=" + this.tripUpdateButtonsAction + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }
}
