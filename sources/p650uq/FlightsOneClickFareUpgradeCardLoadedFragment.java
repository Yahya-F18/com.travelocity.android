package p650uq;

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
import p714wr.FlightsClientSideAnalyticsFragment;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u000f-\"./\u001c+0\u0019\u001f12%)\u001b'BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00063"}, m122960d2 = {"Luq/i;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Luq/i$j;", "selectedFareSection", "Luq/i$g;", "journeyInfoSection", "Luq/i$n;", "upgradeFareSection", "Lmd0/ty;", "cardStatus", "", "fareScrollIndex", "<init>", "(Ljava/lang/String;Luq/i$j;Luq/i$g;Luq/i$n;Lmd0/ty;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Luq/i$j;", "()Luq/i$j;", PhoneLaunchActivity.TAG, "Luq/i$g;", "()Luq/i$g;", "g", "Luq/i$n;", "()Luq/i$n;", "h", "Lmd0/ty;", "b", "()Lmd0/ty;", "i", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "j", "n", "l", "k", "o", "m", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.i, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOneClickFareUpgradeCardLoadedFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SelectedFareSection selectedFareSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final JourneyInfoSection journeyInfoSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final UpgradeFareSection upgradeFareSection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EnumC50792ty cardStatus;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer fareScrollIndex;

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$a;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$a, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$b;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$b, reason: from toString */
    public static final /* data */ class AnalyticsList2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public AnalyticsList2(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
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
            if (!(other instanceof AnalyticsList2)) {
                return false;
            }
            AnalyticsList2 analyticsList2 = (AnalyticsList2) other;
            return Intrinsics.m123810e(this.__typename, analyticsList2.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, analyticsList2.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList2(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$c;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$c, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$d;", "", "", "__typename", "Luq/r0;", "flightsSelectedFareSectionAmenitiesFragment", "<init>", "(Ljava/lang/String;Luq/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/r0;", "()Luq/r0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$d, reason: from toString */
    public static final /* data */ class Content1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment;

        public Content1(@NotNull String __typename, @NotNull FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment) {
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
            if (!(other instanceof Content1)) {
                return false;
            }
            Content1 content1 = (Content1) other;
            return Intrinsics.m123810e(this.__typename, content1.__typename) && Intrinsics.m123810e(this.flightsSelectedFareSectionAmenitiesFragment, content1.flightsSelectedFareSectionAmenitiesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSelectedFareSectionAmenitiesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content1(__typename=" + this.__typename + ", flightsSelectedFareSectionAmenitiesFragment=" + this.flightsSelectedFareSectionAmenitiesFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$e;", "", "", "__typename", "Luq/r0;", "flightsSelectedFareSectionAmenitiesFragment", "<init>", "(Ljava/lang/String;Luq/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/r0;", "()Luq/r0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$e, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$f;", "", "", "__typename", "Lwr/k6;", "flightsDetailsAndFaresPresentation", "<init>", "(Ljava/lang/String;Lwr/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k6;", "()Lwr/k6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$f, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$g;", "", "", "__typename", "Luq/a;", "flightsJourneyInfoSectionFragment", "<init>", "(Ljava/lang/String;Luq/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/a;", "()Luq/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$g, reason: from toString */
    public static final /* data */ class JourneyInfoSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyInfoSectionFragment flightsJourneyInfoSectionFragment;

        public JourneyInfoSection(@NotNull String __typename, @NotNull FlightsJourneyInfoSectionFragment flightsJourneyInfoSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyInfoSectionFragment, "flightsJourneyInfoSectionFragment");
            this.__typename = __typename;
            this.flightsJourneyInfoSectionFragment = flightsJourneyInfoSectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyInfoSectionFragment getFlightsJourneyInfoSectionFragment() {
            return this.flightsJourneyInfoSectionFragment;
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
            if (!(other instanceof JourneyInfoSection)) {
                return false;
            }
            JourneyInfoSection journeyInfoSection = (JourneyInfoSection) other;
            return Intrinsics.m123810e(this.__typename, journeyInfoSection.__typename) && Intrinsics.m123810e(this.flightsJourneyInfoSectionFragment, journeyInfoSection.flightsJourneyInfoSectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyInfoSectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyInfoSection(__typename=" + this.__typename + ", flightsJourneyInfoSectionFragment=" + this.flightsJourneyInfoSectionFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$h;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$h, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$i;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$i, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Luq/i$j;", "", "Luq/i$l;", "title", "Luq/i$e;", "content", "", "Luq/i$c;", "analyticsList", "<init>", "(Luq/i$l;Luq/i$e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luq/i$l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luq/i$l;", "b", "Luq/i$e;", "()Luq/i$e;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$j, reason: from toString */
    public static final /* data */ class SelectedFareSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Content content;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        public SelectedFareSection(Title title, Content content, @NotNull List<AnalyticsList> analyticsList) {
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.title = title;
            this.content = content;
            this.analyticsList = analyticsList;
        }

        @NotNull
        /* renamed from: a */
        public final List<AnalyticsList> m238540a() {
            return this.analyticsList;
        }

        /* renamed from: b, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        /* renamed from: c, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectedFareSection)) {
                return false;
            }
            SelectedFareSection selectedFareSection = (SelectedFareSection) other;
            return Intrinsics.m123810e(this.title, selectedFareSection.title) && Intrinsics.m123810e(this.content, selectedFareSection.content) && Intrinsics.m123810e(this.analyticsList, selectedFareSection.analyticsList);
        }

        public int hashCode() {
            Title title = this.title;
            int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
            Content content = this.content;
            return ((iHashCode + (content != null ? content.hashCode() : 0)) * 31) + this.analyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedFareSection(title=" + this.title + ", content=" + this.content + ", analyticsList=" + this.analyticsList + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$k;", "", "", "__typename", "Luq/z0;", "flightsSelectedFareSectionTitleFragment", "<init>", "(Ljava/lang/String;Luq/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/z0;", "()Luq/z0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$k, reason: from toString */
    public static final /* data */ class Title1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment;

        public Title1(@NotNull String __typename, @NotNull FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment) {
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
            if (!(other instanceof Title1)) {
                return false;
            }
            Title1 title1 = (Title1) other;
            return Intrinsics.m123810e(this.__typename, title1.__typename) && Intrinsics.m123810e(this.flightsSelectedFareSectionTitleFragment, title1.flightsSelectedFareSectionTitleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSelectedFareSectionTitleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title1(__typename=" + this.__typename + ", flightsSelectedFareSectionTitleFragment=" + this.flightsSelectedFareSectionTitleFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$l;", "", "", "__typename", "Luq/z0;", "flightsSelectedFareSectionTitleFragment", "<init>", "(Ljava/lang/String;Luq/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/z0;", "()Luq/z0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$l, reason: from toString */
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0018\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Luq/i$m;", "", "", "accessibilityInfo", "Luq/i$h;", "primaryText", "", "Luq/i$i;", "secondaryText", "Luq/i$a;", "analyticsList", "<init>", "(Ljava/lang/String;Luq/i$h;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/i$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luq/i$h;", "Ljava/util/List;", "d", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$m, reason: from toString */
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
        public final List<AnalyticsList1> analyticsList;

        public UpgradeFarePrice(@NotNull String accessibilityInfo, PrimaryText primaryText, List<SecondaryText> list, @NotNull List<AnalyticsList1> analyticsList) {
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
        public final List<AnalyticsList1> m238548b() {
            return this.analyticsList;
        }

        /* renamed from: c, reason: from getter */
        public final PrimaryText getPrimaryText() {
            return this.primaryText;
        }

        /* renamed from: d */
        public final List<SecondaryText> m238550d() {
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b\u001d\u00101¨\u00062"}, m122960d2 = {"Luq/i$n;", "", "Lmd0/v11;", "cardTheme", "Luq/i$k;", "title", "Luq/i$d;", "content", "Luq/i$f;", "detailsAndFares", "Luq/i$o;", "upgradedAction", "Luq/i$m;", "upgradeFarePrice", "", "Luq/i$b;", "analyticsList", "<init>", "(Lmd0/v11;Luq/i$k;Luq/i$d;Luq/i$f;Luq/i$o;Luq/i$m;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/v11;", "b", "()Lmd0/v11;", "Luq/i$k;", "e", "()Luq/i$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luq/i$d;", "()Luq/i$d;", "d", "Luq/i$f;", "()Luq/i$f;", "Luq/i$o;", "g", "()Luq/i$o;", PhoneLaunchActivity.TAG, "Luq/i$m;", "()Luq/i$m;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$n, reason: from toString */
    public static final /* data */ class UpgradeFareSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final v11 cardTheme;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Title1 title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Content1 content;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DetailsAndFares detailsAndFares;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final UpgradedAction upgradedAction;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final UpgradeFarePrice upgradeFarePrice;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList2> analyticsList;

        public UpgradeFareSection(v11 v11Var, Title1 title1, Content1 content1, DetailsAndFares detailsAndFares, UpgradedAction upgradedAction, UpgradeFarePrice upgradeFarePrice, @NotNull List<AnalyticsList2> analyticsList) {
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.cardTheme = v11Var;
            this.title = title1;
            this.content = content1;
            this.detailsAndFares = detailsAndFares;
            this.upgradedAction = upgradedAction;
            this.upgradeFarePrice = upgradeFarePrice;
            this.analyticsList = analyticsList;
        }

        @NotNull
        /* renamed from: a */
        public final List<AnalyticsList2> m238551a() {
            return this.analyticsList;
        }

        /* renamed from: b, reason: from getter */
        public final v11 getCardTheme() {
            return this.cardTheme;
        }

        /* renamed from: c, reason: from getter */
        public final Content1 getContent() {
            return this.content;
        }

        /* renamed from: d, reason: from getter */
        public final DetailsAndFares getDetailsAndFares() {
            return this.detailsAndFares;
        }

        /* renamed from: e, reason: from getter */
        public final Title1 getTitle() {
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
            Title1 title1 = this.title;
            int iHashCode2 = (iHashCode + (title1 == null ? 0 : title1.hashCode())) * 31;
            Content1 content1 = this.content;
            int iHashCode3 = (iHashCode2 + (content1 == null ? 0 : content1.hashCode())) * 31;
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

    /* compiled from: FlightsOneClickFareUpgradeCardLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i$o;", "", "", "__typename", "Las/x0;", "flightsExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x0;", "()Las/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i$o, reason: from toString */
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

    public FlightsOneClickFareUpgradeCardLoadedFragment(String str, SelectedFareSection selectedFareSection, JourneyInfoSection journeyInfoSection, UpgradeFareSection upgradeFareSection, EnumC50792ty enumC50792ty, Integer num) {
        this.accessibility = str;
        this.selectedFareSection = selectedFareSection;
        this.journeyInfoSection = journeyInfoSection;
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
    public final JourneyInfoSection getJourneyInfoSection() {
        return this.journeyInfoSection;
    }

    /* renamed from: e, reason: from getter */
    public final SelectedFareSection getSelectedFareSection() {
        return this.selectedFareSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeCardLoadedFragment)) {
            return false;
        }
        FlightsOneClickFareUpgradeCardLoadedFragment flightsOneClickFareUpgradeCardLoadedFragment = (FlightsOneClickFareUpgradeCardLoadedFragment) other;
        return Intrinsics.m123810e(this.accessibility, flightsOneClickFareUpgradeCardLoadedFragment.accessibility) && Intrinsics.m123810e(this.selectedFareSection, flightsOneClickFareUpgradeCardLoadedFragment.selectedFareSection) && Intrinsics.m123810e(this.journeyInfoSection, flightsOneClickFareUpgradeCardLoadedFragment.journeyInfoSection) && Intrinsics.m123810e(this.upgradeFareSection, flightsOneClickFareUpgradeCardLoadedFragment.upgradeFareSection) && this.cardStatus == flightsOneClickFareUpgradeCardLoadedFragment.cardStatus && Intrinsics.m123810e(this.fareScrollIndex, flightsOneClickFareUpgradeCardLoadedFragment.fareScrollIndex);
    }

    /* renamed from: f, reason: from getter */
    public final UpgradeFareSection getUpgradeFareSection() {
        return this.upgradeFareSection;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SelectedFareSection selectedFareSection = this.selectedFareSection;
        int iHashCode2 = (iHashCode + (selectedFareSection == null ? 0 : selectedFareSection.hashCode())) * 31;
        JourneyInfoSection journeyInfoSection = this.journeyInfoSection;
        int iHashCode3 = (iHashCode2 + (journeyInfoSection == null ? 0 : journeyInfoSection.hashCode())) * 31;
        UpgradeFareSection upgradeFareSection = this.upgradeFareSection;
        int iHashCode4 = (iHashCode3 + (upgradeFareSection == null ? 0 : upgradeFareSection.hashCode())) * 31;
        EnumC50792ty enumC50792ty = this.cardStatus;
        int iHashCode5 = (iHashCode4 + (enumC50792ty == null ? 0 : enumC50792ty.hashCode())) * 31;
        Integer num = this.fareScrollIndex;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeCardLoadedFragment(accessibility=" + this.accessibility + ", selectedFareSection=" + this.selectedFareSection + ", journeyInfoSection=" + this.journeyInfoSection + ", upgradeFareSection=" + this.upgradeFareSection + ", cardStatus=" + this.cardStatus + ", fareScrollIndex=" + this.fareScrollIndex + ")";
    }
}
