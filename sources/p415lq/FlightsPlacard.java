package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsPlacard.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u000b&*.#\u001a\u001f/\u001d\u001c,(B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Llq/pc;", "Lma/m0;", "", "__typename", "Llq/pc$h;", "onFlightsIconPlacard", "Llq/pc$i;", "onFlightsImagePlacard", "Llq/pc$j;", "onFlightsMarkPlacard", "Llq/pc$g;", "onFlightsBadgePlacard", "Llq/qc;", "flightsPlacardFields", "<init>", "(Ljava/lang/String;Llq/pc$h;Llq/pc$i;Llq/pc$j;Llq/pc$g;Llq/qc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Llq/pc$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/pc$h;", "Llq/pc$i;", "()Llq/pc$i;", "g", "Llq/pc$j;", "()Llq/pc$j;", "h", "Llq/pc$g;", "b", "()Llq/pc$g;", "i", "Llq/qc;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/qc;", "j", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.pc, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsPlacard implements InterfaceC46486m0 {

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
    public final FlightsPlacardFields flightsPlacardFields;

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/pc$a;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$a, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/pc$b;", "", "", "__typename", "Llq/fb;", "flightsMoreInfoLinkFragment", "<init>", "(Ljava/lang/String;Llq/fb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fb;", "()Llq/fb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$b, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/pc$c;", "", "", "__typename", "Llq/fb;", "flightsMoreInfoLinkFragment", "<init>", "(Ljava/lang/String;Llq/fb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fb;", "()Llq/fb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$c, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/pc$d;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Icon(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon) && Intrinsics.m123810e(this.id, ((Icon) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ")";
        }
    }

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/pc$e;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$e, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/pc$f;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$f, reason: from toString */
    public static final /* data */ class Mark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Mark(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Mark) && Intrinsics.m123810e(this.id, ((Mark) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(id=" + this.id + ")";
        }
    }

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Llq/pc$g;", "", "Llq/pc$a;", "badge", "Llq/pc$b;", "headingWithMoreInfo", "<init>", "(Llq/pc$a;Llq/pc$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/pc$a;", "()Llq/pc$a;", "b", "Llq/pc$b;", "()Llq/pc$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$g, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Llq/pc$h;", "", "Llq/pc$d;", IconElement.JSON_PROPERTY_ICON, "Llq/pc$c;", "headingWithMoreInfo", "Llq/pc$k;", "placardHeading", "<init>", "(Llq/pc$d;Llq/pc$c;Llq/pc$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/pc$d;", "b", "()Llq/pc$d;", "Llq/pc$c;", "()Llq/pc$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/pc$k;", "()Llq/pc$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$h, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llq/pc$i;", "", "Llq/pc$e;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Llq/pc$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/pc$e;", "()Llq/pc$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$i, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llq/pc$j;", "", "Llq/pc$f;", "mark", "<init>", "(Llq/pc$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/pc$f;", "()Llq/pc$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$j, reason: from toString */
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

    /* compiled from: FlightsPlacard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/pc$k;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.pc$k, reason: from toString */
    public static final /* data */ class PlacardHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public PlacardHeading(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PlacardHeading) && Intrinsics.m123810e(this.text, ((PlacardHeading) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlacardHeading(text=" + this.text + ")";
        }
    }

    public FlightsPlacard(@NotNull String __typename, OnFlightsIconPlacard onFlightsIconPlacard, OnFlightsImagePlacard onFlightsImagePlacard, OnFlightsMarkPlacard onFlightsMarkPlacard, OnFlightsBadgePlacard onFlightsBadgePlacard, @NotNull FlightsPlacardFields flightsPlacardFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(flightsPlacardFields, "flightsPlacardFields");
        this.__typename = __typename;
        this.onFlightsIconPlacard = onFlightsIconPlacard;
        this.onFlightsImagePlacard = onFlightsImagePlacard;
        this.onFlightsMarkPlacard = onFlightsMarkPlacard;
        this.onFlightsBadgePlacard = onFlightsBadgePlacard;
        this.flightsPlacardFields = flightsPlacardFields;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsPlacardFields getFlightsPlacardFields() {
        return this.flightsPlacardFields;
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
        if (!(other instanceof FlightsPlacard)) {
            return false;
        }
        FlightsPlacard flightsPlacard = (FlightsPlacard) other;
        return Intrinsics.m123810e(this.__typename, flightsPlacard.__typename) && Intrinsics.m123810e(this.onFlightsIconPlacard, flightsPlacard.onFlightsIconPlacard) && Intrinsics.m123810e(this.onFlightsImagePlacard, flightsPlacard.onFlightsImagePlacard) && Intrinsics.m123810e(this.onFlightsMarkPlacard, flightsPlacard.onFlightsMarkPlacard) && Intrinsics.m123810e(this.onFlightsBadgePlacard, flightsPlacard.onFlightsBadgePlacard) && Intrinsics.m123810e(this.flightsPlacardFields, flightsPlacard.flightsPlacardFields);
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
        return ((iHashCode4 + (onFlightsBadgePlacard != null ? onFlightsBadgePlacard.hashCode() : 0)) * 31) + this.flightsPlacardFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsPlacard(__typename=" + this.__typename + ", onFlightsIconPlacard=" + this.onFlightsIconPlacard + ", onFlightsImagePlacard=" + this.onFlightsImagePlacard + ", onFlightsMarkPlacard=" + this.onFlightsMarkPlacard + ", onFlightsBadgePlacard=" + this.onFlightsBadgePlacard + ", flightsPlacardFields=" + this.flightsPlacardFields + ")";
    }
}
