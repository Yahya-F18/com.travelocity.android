package p488or;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC50792ty;
import md0.v11;
import org.jetbrains.annotations.NotNull;
import p650uq.FlightsSelectedFareSectionAmenitiesFragment;
import p650uq.FlightsSelectedFareSectionTitleFragment;
import p714wr.FlightsClientSideAnalyticsFragment;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\n#\u001f!\u0015$%\u0018\u001b\u001d\u0017B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, m122960d2 = {"Lor/g;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lor/g$i;", "upgradeFareSection", "Lmd0/ty;", "cardStatus", "", "fareScrollIndex", "<init>", "(Ljava/lang/String;Lor/g$i;Lmd0/ty;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lor/g$i;", "()Lor/g$i;", PhoneLaunchActivity.TAG, "Lmd0/ty;", "b", "()Lmd0/ty;", "g", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "i", "j", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: or.g, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UpgradeFareSection upgradeFareSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC50792ty cardStatus;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Integer fareScrollIndex;

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$a;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$a, reason: from toString */
    public static final /* data */ class AnalyticsList1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public AnalyticsList1(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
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
            if (!(other instanceof AnalyticsList1)) {
                return false;
            }
            AnalyticsList1 analyticsList1 = (AnalyticsList1) other;
            return Intrinsics.m123810e(this.__typename, analyticsList1.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, analyticsList1.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList1(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$b;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$b, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public AnalyticsList(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, analyticsList.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$c;", "", "", "__typename", "Luq/r0;", "flightsSelectedFareSectionAmenitiesFragment", "<init>", "(Ljava/lang/String;Luq/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/r0;", "()Luq/r0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment;

        public Content(@NotNull String __typename, @NotNull FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSelectedFareSectionAmenitiesFragment, "flightsSelectedFareSectionAmenitiesFragment");
            this.__typename = __typename;
            this.flightsSelectedFareSectionAmenitiesFragment = flightsSelectedFareSectionAmenitiesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSelectedFareSectionAmenitiesFragment getFlightsSelectedFareSectionAmenitiesFragment() {
            return this.flightsSelectedFareSectionAmenitiesFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.flightsSelectedFareSectionAmenitiesFragment, content.flightsSelectedFareSectionAmenitiesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSelectedFareSectionAmenitiesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", flightsSelectedFareSectionAmenitiesFragment=" + this.flightsSelectedFareSectionAmenitiesFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$d;", "", "", "__typename", "Lwr/k6;", "flightsDetailsAndFaresPresentation", "<init>", "(Ljava/lang/String;Lwr/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k6;", "()Lwr/k6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$d, reason: from toString */
    public static final /* data */ class DetailsAndFares {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;

        public DetailsAndFares(@NotNull String __typename, @NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "flightsDetailsAndFaresPresentation");
            this.__typename = __typename;
            this.flightsDetailsAndFaresPresentation = flightsDetailsAndFaresPresentation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresPresentation getFlightsDetailsAndFaresPresentation() {
            return this.flightsDetailsAndFaresPresentation;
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
            if (!(other instanceof DetailsAndFares)) {
                return false;
            }
            DetailsAndFares detailsAndFares = (DetailsAndFares) other;
            return Intrinsics.m123810e(this.__typename, detailsAndFares.__typename) && Intrinsics.m123810e(this.flightsDetailsAndFaresPresentation, detailsAndFares.flightsDetailsAndFaresPresentation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailsAndFaresPresentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsAndFares(__typename=" + this.__typename + ", flightsDetailsAndFaresPresentation=" + this.flightsDetailsAndFaresPresentation + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$e;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$e, reason: from toString */
    public static final /* data */ class PrimaryText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public PrimaryText(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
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
            if (!(other instanceof PrimaryText)) {
                return false;
            }
            PrimaryText primaryText = (PrimaryText) other;
            return Intrinsics.m123810e(this.__typename, primaryText.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, primaryText.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryText(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$f;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$f, reason: from toString */
    public static final /* data */ class SecondaryText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public SecondaryText(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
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
            if (!(other instanceof SecondaryText)) {
                return false;
            }
            SecondaryText secondaryText = (SecondaryText) other;
            return Intrinsics.m123810e(this.__typename, secondaryText.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, secondaryText.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryText(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$g;", "", "", "__typename", "Luq/z0;", "flightsSelectedFareSectionTitleFragment", "<init>", "(Ljava/lang/String;Luq/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/z0;", "()Luq/z0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$g, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment;

        public Title(@NotNull String __typename, @NotNull FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSelectedFareSectionTitleFragment, "flightsSelectedFareSectionTitleFragment");
            this.__typename = __typename;
            this.flightsSelectedFareSectionTitleFragment = flightsSelectedFareSectionTitleFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSelectedFareSectionTitleFragment getFlightsSelectedFareSectionTitleFragment() {
            return this.flightsSelectedFareSectionTitleFragment;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.flightsSelectedFareSectionTitleFragment, title.flightsSelectedFareSectionTitleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSelectedFareSectionTitleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", flightsSelectedFareSectionTitleFragment=" + this.flightsSelectedFareSectionTitleFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0018\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lor/g$h;", "", "", "accessibilityInfo", "Lor/g$e;", "primaryText", "", "Lor/g$f;", "secondaryText", "Lor/g$b;", "analyticsList", "<init>", "(Ljava/lang/String;Lor/g$e;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lor/g$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lor/g$e;", "Ljava/util/List;", "d", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$h, reason: from toString */
    public static final /* data */ class UpgradeFarePrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PrimaryText primaryText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<SecondaryText> secondaryText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        public UpgradeFarePrice(@NotNull String accessibilityInfo, PrimaryText primaryText, List<SecondaryText> list, @NotNull List<AnalyticsList> analyticsList) {
            Intrinsics.checkNotNullParameter(accessibilityInfo, "accessibilityInfo");
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.accessibilityInfo = accessibilityInfo;
            this.primaryText = primaryText;
            this.secondaryText = list;
            this.analyticsList = analyticsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityInfo() {
            return this.accessibilityInfo;
        }

        @NotNull
        /* renamed from: b */
        public final List<AnalyticsList> m182258b() {
            return this.analyticsList;
        }

        /* renamed from: c, reason: from getter */
        public final PrimaryText getPrimaryText() {
            return this.primaryText;
        }

        /* renamed from: d */
        public final List<SecondaryText> m182260d() {
            return this.secondaryText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpgradeFarePrice)) {
                return false;
            }
            UpgradeFarePrice upgradeFarePrice = (UpgradeFarePrice) other;
            return Intrinsics.m123810e(this.accessibilityInfo, upgradeFarePrice.accessibilityInfo) && Intrinsics.m123810e(this.primaryText, upgradeFarePrice.primaryText) && Intrinsics.m123810e(this.secondaryText, upgradeFarePrice.secondaryText) && Intrinsics.m123810e(this.analyticsList, upgradeFarePrice.analyticsList);
        }

        public int hashCode() {
            int iHashCode = this.accessibilityInfo.hashCode() * 31;
            PrimaryText primaryText = this.primaryText;
            int iHashCode2 = (iHashCode + (primaryText == null ? 0 : primaryText.hashCode())) * 31;
            List<SecondaryText> list = this.secondaryText;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.analyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpgradeFarePrice(accessibilityInfo=" + this.accessibilityInfo + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", analyticsList=" + this.analyticsList + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b\u001d\u00101¨\u00062"}, m122960d2 = {"Lor/g$i;", "", "Lmd0/v11;", "cardTheme", "Lor/g$g;", "title", "Lor/g$c;", "content", "Lor/g$d;", "detailsAndFares", "Lor/g$j;", "upgradedAction", "Lor/g$h;", "upgradeFarePrice", "", "Lor/g$a;", "analyticsList", "<init>", "(Lmd0/v11;Lor/g$g;Lor/g$c;Lor/g$d;Lor/g$j;Lor/g$h;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/v11;", "b", "()Lmd0/v11;", "Lor/g$g;", "e", "()Lor/g$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lor/g$c;", "()Lor/g$c;", "d", "Lor/g$d;", "()Lor/g$d;", "Lor/g$j;", "g", "()Lor/g$j;", PhoneLaunchActivity.TAG, "Lor/g$h;", "()Lor/g$h;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$i, reason: from toString */
    public static final /* data */ class UpgradeFareSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final v11 cardTheme;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Title title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Content content;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DetailsAndFares detailsAndFares;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final UpgradedAction upgradedAction;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final UpgradeFarePrice upgradeFarePrice;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList1> analyticsList;

        public UpgradeFareSection(v11 v11Var, Title title, Content content, DetailsAndFares detailsAndFares, UpgradedAction upgradedAction, UpgradeFarePrice upgradeFarePrice, @NotNull List<AnalyticsList1> analyticsList) {
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.cardTheme = v11Var;
            this.title = title;
            this.content = content;
            this.detailsAndFares = detailsAndFares;
            this.upgradedAction = upgradedAction;
            this.upgradeFarePrice = upgradeFarePrice;
            this.analyticsList = analyticsList;
        }

        @NotNull
        /* renamed from: a */
        public final List<AnalyticsList1> m182261a() {
            return this.analyticsList;
        }

        /* renamed from: b, reason: from getter */
        public final v11 getCardTheme() {
            return this.cardTheme;
        }

        /* renamed from: c, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        /* renamed from: d, reason: from getter */
        public final DetailsAndFares getDetailsAndFares() {
            return this.detailsAndFares;
        }

        /* renamed from: e, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpgradeFareSection)) {
                return false;
            }
            UpgradeFareSection upgradeFareSection = (UpgradeFareSection) other;
            return this.cardTheme == upgradeFareSection.cardTheme && Intrinsics.m123810e(this.title, upgradeFareSection.title) && Intrinsics.m123810e(this.content, upgradeFareSection.content) && Intrinsics.m123810e(this.detailsAndFares, upgradeFareSection.detailsAndFares) && Intrinsics.m123810e(this.upgradedAction, upgradeFareSection.upgradedAction) && Intrinsics.m123810e(this.upgradeFarePrice, upgradeFareSection.upgradeFarePrice) && Intrinsics.m123810e(this.analyticsList, upgradeFareSection.analyticsList);
        }

        /* renamed from: f, reason: from getter */
        public final UpgradeFarePrice getUpgradeFarePrice() {
            return this.upgradeFarePrice;
        }

        /* renamed from: g, reason: from getter */
        public final UpgradedAction getUpgradedAction() {
            return this.upgradedAction;
        }

        public int hashCode() {
            v11 v11Var = this.cardTheme;
            int iHashCode = (v11Var == null ? 0 : v11Var.hashCode()) * 31;
            Title title = this.title;
            int iHashCode2 = (iHashCode + (title == null ? 0 : title.hashCode())) * 31;
            Content content = this.content;
            int iHashCode3 = (iHashCode2 + (content == null ? 0 : content.hashCode())) * 31;
            DetailsAndFares detailsAndFares = this.detailsAndFares;
            int iHashCode4 = (iHashCode3 + (detailsAndFares == null ? 0 : detailsAndFares.hashCode())) * 31;
            UpgradedAction upgradedAction = this.upgradedAction;
            int iHashCode5 = (iHashCode4 + (upgradedAction == null ? 0 : upgradedAction.hashCode())) * 31;
            UpgradeFarePrice upgradeFarePrice = this.upgradeFarePrice;
            return ((iHashCode5 + (upgradeFarePrice != null ? upgradeFarePrice.hashCode() : 0)) * 31) + this.analyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpgradeFareSection(cardTheme=" + this.cardTheme + ", title=" + this.title + ", content=" + this.content + ", detailsAndFares=" + this.detailsAndFares + ", upgradedAction=" + this.upgradedAction + ", upgradeFarePrice=" + this.upgradeFarePrice + ", analyticsList=" + this.analyticsList + ")";
        }
    }

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/g$j;", "", "", "__typename", "Las/x0;", "flightsExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x0;", "()Las/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.g$j, reason: from toString */
    public static final /* data */ class UpgradedAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;

        public UpgradedAction(@NotNull String __typename, @NotNull FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceActionButtonFragment, "flightsExperienceActionButtonFragment");
            this.__typename = __typename;
            this.flightsExperienceActionButtonFragment = flightsExperienceActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceActionButtonFragment getFlightsExperienceActionButtonFragment() {
            return this.flightsExperienceActionButtonFragment;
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
            if (!(other instanceof UpgradedAction)) {
                return false;
            }
            UpgradedAction upgradedAction = (UpgradedAction) other;
            return Intrinsics.m123810e(this.__typename, upgradedAction.__typename) && Intrinsics.m123810e(this.flightsExperienceActionButtonFragment, upgradedAction.flightsExperienceActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpgradedAction(__typename=" + this.__typename + ", flightsExperienceActionButtonFragment=" + this.flightsExperienceActionButtonFragment + ")";
        }
    }

    public FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment(String str, UpgradeFareSection upgradeFareSection, EnumC50792ty enumC50792ty, Integer num) {
        this.accessibility = str;
        this.upgradeFareSection = upgradeFareSection;
        this.cardStatus = enumC50792ty;
        this.fareScrollIndex = num;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC50792ty getCardStatus() {
        return this.cardStatus;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getFareScrollIndex() {
        return this.fareScrollIndex;
    }

    /* renamed from: d, reason: from getter */
    public final UpgradeFareSection getUpgradeFareSection() {
        return this.upgradeFareSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment)) {
            return false;
        }
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment flightsOneClickRefundabilityFareUpgradeCardLoadedFragment = (FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment) other;
        return Intrinsics.m123810e(this.accessibility, flightsOneClickRefundabilityFareUpgradeCardLoadedFragment.accessibility) && Intrinsics.m123810e(this.upgradeFareSection, flightsOneClickRefundabilityFareUpgradeCardLoadedFragment.upgradeFareSection) && this.cardStatus == flightsOneClickRefundabilityFareUpgradeCardLoadedFragment.cardStatus && Intrinsics.m123810e(this.fareScrollIndex, flightsOneClickRefundabilityFareUpgradeCardLoadedFragment.fareScrollIndex);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UpgradeFareSection upgradeFareSection = this.upgradeFareSection;
        int iHashCode2 = (iHashCode + (upgradeFareSection == null ? 0 : upgradeFareSection.hashCode())) * 31;
        EnumC50792ty enumC50792ty = this.cardStatus;
        int iHashCode3 = (iHashCode2 + (enumC50792ty == null ? 0 : enumC50792ty.hashCode())) * 31;
        Integer num = this.fareScrollIndex;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment(accessibility=" + this.accessibility + ", upgradeFareSection=" + this.upgradeFareSection + ", cardStatus=" + this.cardStatus + ", fareScrollIndex=" + this.fareScrollIndex + ")";
    }
}
