package p712wp;

import as.FlightsIconFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsStandardBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsMoreInfoLinkFragment;
import p714wr.EGDSHeadingFragment;

/* compiled from: FlightsMessagingCardsFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u000b&*.#\u001a\u001f/\u001d\u001c,(B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Lwp/e;", "Lma/m0;", "", "__typename", "Lwp/e$h;", "onFlightsIconPlacard", "Lwp/e$i;", "onFlightsImagePlacard", "Lwp/e$j;", "onFlightsMarkPlacard", "Lwp/e$g;", "onFlightsBadgePlacard", "Lwp/a;", "flightsMessagingCardPlacardFields", "<init>", "(Ljava/lang/String;Lwp/e$h;Lwp/e$i;Lwp/e$j;Lwp/e$g;Lwp/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lwp/e$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwp/e$h;", "Lwp/e$i;", "()Lwp/e$i;", "g", "Lwp/e$j;", "()Lwp/e$j;", "h", "Lwp/e$g;", "b", "()Lwp/e$g;", "i", "Lwp/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwp/a;", "j", "k", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wp.e, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsMessagingCardsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnFlightsIconPlacard onFlightsIconPlacard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnFlightsImagePlacard onFlightsImagePlacard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnFlightsMarkPlacard onFlightsMarkPlacard;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnFlightsBadgePlacard onFlightsBadgePlacard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsMessagingCardPlacardFields flightsMessagingCardPlacardFields;

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwp/e$a;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwp/e$b;", "", "", "__typename", "Llq/fb;", "flightsMoreInfoLinkFragment", "<init>", "(Ljava/lang/String;Llq/fb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fb;", "()Llq/fb;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$b, reason: from toString */
    public static final /* data */ class HeadingWithMoreInfo1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment;

        public HeadingWithMoreInfo1(@NotNull String __typename, @NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "flightsMoreInfoLinkFragment");
            this.__typename = __typename;
            this.flightsMoreInfoLinkFragment = flightsMoreInfoLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMoreInfoLinkFragment getFlightsMoreInfoLinkFragment() {
            return this.flightsMoreInfoLinkFragment;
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
            if (!(other instanceof HeadingWithMoreInfo1)) {
                return false;
            }
            HeadingWithMoreInfo1 headingWithMoreInfo1 = (HeadingWithMoreInfo1) other;
            return Intrinsics.m123810e(this.__typename, headingWithMoreInfo1.__typename) && Intrinsics.m123810e(this.flightsMoreInfoLinkFragment, headingWithMoreInfo1.flightsMoreInfoLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMoreInfoLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeadingWithMoreInfo1(__typename=" + this.__typename + ", flightsMoreInfoLinkFragment=" + this.flightsMoreInfoLinkFragment + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwp/e$c;", "", "", "__typename", "Llq/fb;", "flightsMoreInfoLinkFragment", "<init>", "(Ljava/lang/String;Llq/fb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fb;", "()Llq/fb;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$c, reason: from toString */
    public static final /* data */ class HeadingWithMoreInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment;

        public HeadingWithMoreInfo(@NotNull String __typename, @NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "flightsMoreInfoLinkFragment");
            this.__typename = __typename;
            this.flightsMoreInfoLinkFragment = flightsMoreInfoLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMoreInfoLinkFragment getFlightsMoreInfoLinkFragment() {
            return this.flightsMoreInfoLinkFragment;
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
            if (!(other instanceof HeadingWithMoreInfo)) {
                return false;
            }
            HeadingWithMoreInfo headingWithMoreInfo = (HeadingWithMoreInfo) other;
            return Intrinsics.m123810e(this.__typename, headingWithMoreInfo.__typename) && Intrinsics.m123810e(this.flightsMoreInfoLinkFragment, headingWithMoreInfo.flightsMoreInfoLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMoreInfoLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeadingWithMoreInfo(__typename=" + this.__typename + ", flightsMoreInfoLinkFragment=" + this.flightsMoreInfoLinkFragment + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwp/e$d;", "", "", "__typename", "Las/d1;", "flightsIconFragment", "<init>", "(Ljava/lang/String;Las/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/d1;", "()Las/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconFragment flightsIconFragment;

        public Icon(@NotNull String __typename, @NotNull FlightsIconFragment flightsIconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconFragment, "flightsIconFragment");
            this.__typename = __typename;
            this.flightsIconFragment = flightsIconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconFragment getFlightsIconFragment() {
            return this.flightsIconFragment;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.flightsIconFragment, icon.flightsIconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", flightsIconFragment=" + this.flightsIconFragment + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwp/e$e;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$e, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public Image(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.m123810e(this.url, ((Image) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(url=" + this.url + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwp/e$f;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$f, reason: from toString */
    public static final /* data */ class Mark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Mark mark;

        public Mark(@NotNull String __typename, @NotNull ke.Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.m123810e(this.__typename, mark.__typename) && Intrinsics.m123810e(this.mark, mark.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwp/e$g;", "", "Lwp/e$a;", "badge", "Lwp/e$b;", "headingWithMoreInfo", "<init>", "(Lwp/e$a;Lwp/e$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwp/e$a;", "()Lwp/e$a;", "b", "Lwp/e$b;", "()Lwp/e$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$g, reason: from toString */
    public static final /* data */ class OnFlightsBadgePlacard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Badge badge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HeadingWithMoreInfo1 headingWithMoreInfo;

        public OnFlightsBadgePlacard(@NotNull Badge badge, HeadingWithMoreInfo1 headingWithMoreInfo1) {
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
            this.headingWithMoreInfo = headingWithMoreInfo1;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        /* renamed from: b, reason: from getter */
        public final HeadingWithMoreInfo1 getHeadingWithMoreInfo() {
            return this.headingWithMoreInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsBadgePlacard)) {
                return false;
            }
            OnFlightsBadgePlacard onFlightsBadgePlacard = (OnFlightsBadgePlacard) other;
            return Intrinsics.m123810e(this.badge, onFlightsBadgePlacard.badge) && Intrinsics.m123810e(this.headingWithMoreInfo, onFlightsBadgePlacard.headingWithMoreInfo);
        }

        public int hashCode() {
            int iHashCode = this.badge.hashCode() * 31;
            HeadingWithMoreInfo1 headingWithMoreInfo1 = this.headingWithMoreInfo;
            return iHashCode + (headingWithMoreInfo1 == null ? 0 : headingWithMoreInfo1.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnFlightsBadgePlacard(badge=" + this.badge + ", headingWithMoreInfo=" + this.headingWithMoreInfo + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwp/e$h;", "", "Lwp/e$d;", IconElement.JSON_PROPERTY_ICON, "Lwp/e$c;", "headingWithMoreInfo", "Lwp/e$k;", "placardHeading", "<init>", "(Lwp/e$d;Lwp/e$c;Lwp/e$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwp/e$d;", "b", "()Lwp/e$d;", "Lwp/e$c;", "()Lwp/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwp/e$k;", "()Lwp/e$k;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$h, reason: from toString */
    public static final /* data */ class OnFlightsIconPlacard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HeadingWithMoreInfo headingWithMoreInfo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PlacardHeading placardHeading;

        public OnFlightsIconPlacard(Icon icon, HeadingWithMoreInfo headingWithMoreInfo, PlacardHeading placardHeading) {
            this.icon = icon;
            this.headingWithMoreInfo = headingWithMoreInfo;
            this.placardHeading = placardHeading;
        }

        /* renamed from: a, reason: from getter */
        public final HeadingWithMoreInfo getHeadingWithMoreInfo() {
            return this.headingWithMoreInfo;
        }

        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final PlacardHeading getPlacardHeading() {
            return this.placardHeading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsIconPlacard)) {
                return false;
            }
            OnFlightsIconPlacard onFlightsIconPlacard = (OnFlightsIconPlacard) other;
            return Intrinsics.m123810e(this.icon, onFlightsIconPlacard.icon) && Intrinsics.m123810e(this.headingWithMoreInfo, onFlightsIconPlacard.headingWithMoreInfo) && Intrinsics.m123810e(this.placardHeading, onFlightsIconPlacard.placardHeading);
        }

        public int hashCode() {
            Icon icon = this.icon;
            int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
            HeadingWithMoreInfo headingWithMoreInfo = this.headingWithMoreInfo;
            int iHashCode2 = (iHashCode + (headingWithMoreInfo == null ? 0 : headingWithMoreInfo.hashCode())) * 31;
            PlacardHeading placardHeading = this.placardHeading;
            return iHashCode2 + (placardHeading != null ? placardHeading.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnFlightsIconPlacard(icon=" + this.icon + ", headingWithMoreInfo=" + this.headingWithMoreInfo + ", placardHeading=" + this.placardHeading + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwp/e$i;", "", "Lwp/e$e;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lwp/e$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwp/e$e;", "()Lwp/e$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$i, reason: from toString */
    public static final /* data */ class OnFlightsImagePlacard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public OnFlightsImagePlacard(@NotNull Image image) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsImagePlacard) && Intrinsics.m123810e(this.image, ((OnFlightsImagePlacard) other).image);
        }

        public int hashCode() {
            return this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsImagePlacard(image=" + this.image + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwp/e$j;", "", "Lwp/e$f;", "mark", "<init>", "(Lwp/e$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwp/e$f;", "()Lwp/e$f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$j, reason: from toString */
    public static final /* data */ class OnFlightsMarkPlacard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Mark mark;

        public OnFlightsMarkPlacard(Mark mark) {
            this.mark = mark;
        }

        /* renamed from: a, reason: from getter */
        public final Mark getMark() {
            return this.mark;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsMarkPlacard) && Intrinsics.m123810e(this.mark, ((OnFlightsMarkPlacard) other).mark);
        }

        public int hashCode() {
            Mark mark = this.mark;
            if (mark == null) {
                return 0;
            }
            return mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsMarkPlacard(mark=" + this.mark + ")";
        }
    }

    /* compiled from: FlightsMessagingCardsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwp/e$k;", "", "", "__typename", "Lwr/z;", "eGDSHeadingFragment", "<init>", "(Ljava/lang/String;Lwr/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/z;", "()Lwr/z;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp.e$k, reason: from toString */
    public static final /* data */ class PlacardHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSHeadingFragment eGDSHeadingFragment;

        public PlacardHeading(@NotNull String __typename, @NotNull EGDSHeadingFragment eGDSHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSHeadingFragment, "eGDSHeadingFragment");
            this.__typename = __typename;
            this.eGDSHeadingFragment = eGDSHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSHeadingFragment getEGDSHeadingFragment() {
            return this.eGDSHeadingFragment;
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
            if (!(other instanceof PlacardHeading)) {
                return false;
            }
            PlacardHeading placardHeading = (PlacardHeading) other;
            return Intrinsics.m123810e(this.__typename, placardHeading.__typename) && Intrinsics.m123810e(this.eGDSHeadingFragment, placardHeading.eGDSHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlacardHeading(__typename=" + this.__typename + ", eGDSHeadingFragment=" + this.eGDSHeadingFragment + ")";
        }
    }

    public FlightsMessagingCardsFragment(@NotNull String __typename, OnFlightsIconPlacard onFlightsIconPlacard, OnFlightsImagePlacard onFlightsImagePlacard, OnFlightsMarkPlacard onFlightsMarkPlacard, OnFlightsBadgePlacard onFlightsBadgePlacard, @NotNull FlightsMessagingCardPlacardFields flightsMessagingCardPlacardFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(flightsMessagingCardPlacardFields, "flightsMessagingCardPlacardFields");
        this.__typename = __typename;
        this.onFlightsIconPlacard = onFlightsIconPlacard;
        this.onFlightsImagePlacard = onFlightsImagePlacard;
        this.onFlightsMarkPlacard = onFlightsMarkPlacard;
        this.onFlightsBadgePlacard = onFlightsBadgePlacard;
        this.flightsMessagingCardPlacardFields = flightsMessagingCardPlacardFields;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsMessagingCardPlacardFields getFlightsMessagingCardPlacardFields() {
        return this.flightsMessagingCardPlacardFields;
    }

    /* renamed from: b, reason: from getter */
    public final OnFlightsBadgePlacard getOnFlightsBadgePlacard() {
        return this.onFlightsBadgePlacard;
    }

    /* renamed from: c, reason: from getter */
    public final OnFlightsIconPlacard getOnFlightsIconPlacard() {
        return this.onFlightsIconPlacard;
    }

    /* renamed from: d, reason: from getter */
    public final OnFlightsImagePlacard getOnFlightsImagePlacard() {
        return this.onFlightsImagePlacard;
    }

    /* renamed from: e, reason: from getter */
    public final OnFlightsMarkPlacard getOnFlightsMarkPlacard() {
        return this.onFlightsMarkPlacard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsMessagingCardsFragment)) {
            return false;
        }
        FlightsMessagingCardsFragment flightsMessagingCardsFragment = (FlightsMessagingCardsFragment) other;
        return Intrinsics.m123810e(this.__typename, flightsMessagingCardsFragment.__typename) && Intrinsics.m123810e(this.onFlightsIconPlacard, flightsMessagingCardsFragment.onFlightsIconPlacard) && Intrinsics.m123810e(this.onFlightsImagePlacard, flightsMessagingCardsFragment.onFlightsImagePlacard) && Intrinsics.m123810e(this.onFlightsMarkPlacard, flightsMessagingCardsFragment.onFlightsMarkPlacard) && Intrinsics.m123810e(this.onFlightsBadgePlacard, flightsMessagingCardsFragment.onFlightsBadgePlacard) && Intrinsics.m123810e(this.flightsMessagingCardPlacardFields, flightsMessagingCardsFragment.flightsMessagingCardPlacardFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnFlightsIconPlacard onFlightsIconPlacard = this.onFlightsIconPlacard;
        int iHashCode2 = (iHashCode + (onFlightsIconPlacard == null ? 0 : onFlightsIconPlacard.hashCode())) * 31;
        OnFlightsImagePlacard onFlightsImagePlacard = this.onFlightsImagePlacard;
        int iHashCode3 = (iHashCode2 + (onFlightsImagePlacard == null ? 0 : onFlightsImagePlacard.hashCode())) * 31;
        OnFlightsMarkPlacard onFlightsMarkPlacard = this.onFlightsMarkPlacard;
        int iHashCode4 = (iHashCode3 + (onFlightsMarkPlacard == null ? 0 : onFlightsMarkPlacard.hashCode())) * 31;
        OnFlightsBadgePlacard onFlightsBadgePlacard = this.onFlightsBadgePlacard;
        return ((iHashCode4 + (onFlightsBadgePlacard != null ? onFlightsBadgePlacard.hashCode() : 0)) * 31) + this.flightsMessagingCardPlacardFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsMessagingCardsFragment(__typename=" + this.__typename + ", onFlightsIconPlacard=" + this.onFlightsIconPlacard + ", onFlightsImagePlacard=" + this.onFlightsImagePlacard + ", onFlightsMarkPlacard=" + this.onFlightsMarkPlacard + ", onFlightsBadgePlacard=" + this.onFlightsBadgePlacard + ", flightsMessagingCardPlacardFields=" + this.flightsMessagingCardPlacardFields + ")";
    }
}
