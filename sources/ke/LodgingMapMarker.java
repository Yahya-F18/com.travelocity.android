package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.qn0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p813zj.Coordinates;

/* compiled from: LodgingMapMarker.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b*BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010\u0010R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b*\u0010\u0010¨\u0006+"}, m122960d2 = {"Lke/h2;", "Lma/m0;", "Lke/h2$a;", "card", "Lmd0/qn0;", "markerStatus", "Lke/h2$b;", "markerPosition", "", "", "markerIconType", "markerType", "lodgingMapMarkerText", "<init>", "(Lke/h2$a;Lmd0/qn0;Lke/h2$b;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lke/h2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/h2$a;", "e", "Lmd0/qn0;", "()Lmd0/qn0;", PhoneLaunchActivity.TAG, "Lke/h2$b;", "()Lke/h2$b;", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "h", "Ljava/lang/String;", "i", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.h2, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class LodgingMapMarker implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Card card;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final qn0 markerStatus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final MarkerPosition markerPosition;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> markerIconType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String markerType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lodgingMapMarkerText;

    /* compiled from: LodgingMapMarker.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/h2$a;", "", "", "__typename", "Loy/c1;", "lodgingCard", "<init>", "(Ljava/lang/String;Loy/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1;", "()Loy/c1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.h2$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCard lodgingCard;

        public Card(@NotNull String __typename, @NotNull LodgingCard lodgingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
            this.__typename = __typename;
            this.lodgingCard = lodgingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCard getLodgingCard() {
            return this.lodgingCard;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.lodgingCard, card.lodgingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", lodgingCard=" + this.lodgingCard + ")";
        }
    }

    /* compiled from: LodgingMapMarker.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/h2$b;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.h2$b, reason: from toString */
    public static final /* data */ class MarkerPosition {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Coordinates coordinates;

        public MarkerPosition(@NotNull String __typename, @NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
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
            if (!(other instanceof MarkerPosition)) {
                return false;
            }
            MarkerPosition markerPosition = (MarkerPosition) other;
            return Intrinsics.m123810e(this.__typename, markerPosition.__typename) && Intrinsics.m123810e(this.coordinates, markerPosition.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "MarkerPosition(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    public LodgingMapMarker(Card card, qn0 qn0Var, @NotNull MarkerPosition markerPosition, @NotNull List<String> markerIconType, @NotNull String markerType, @NotNull String lodgingMapMarkerText) {
        Intrinsics.checkNotNullParameter(markerPosition, "markerPosition");
        Intrinsics.checkNotNullParameter(markerIconType, "markerIconType");
        Intrinsics.checkNotNullParameter(markerType, "markerType");
        Intrinsics.checkNotNullParameter(lodgingMapMarkerText, "lodgingMapMarkerText");
        this.card = card;
        this.markerStatus = qn0Var;
        this.markerPosition = markerPosition;
        this.markerIconType = markerIconType;
        this.markerType = markerType;
        this.lodgingMapMarkerText = lodgingMapMarkerText;
    }

    /* renamed from: a, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLodgingMapMarkerText() {
        return this.lodgingMapMarkerText;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m120647c() {
        return this.markerIconType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final MarkerPosition getMarkerPosition() {
        return this.markerPosition;
    }

    /* renamed from: e, reason: from getter */
    public final qn0 getMarkerStatus() {
        return this.markerStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingMapMarker)) {
            return false;
        }
        LodgingMapMarker lodgingMapMarker = (LodgingMapMarker) other;
        return Intrinsics.m123810e(this.card, lodgingMapMarker.card) && this.markerStatus == lodgingMapMarker.markerStatus && Intrinsics.m123810e(this.markerPosition, lodgingMapMarker.markerPosition) && Intrinsics.m123810e(this.markerIconType, lodgingMapMarker.markerIconType) && Intrinsics.m123810e(this.markerType, lodgingMapMarker.markerType) && Intrinsics.m123810e(this.lodgingMapMarkerText, lodgingMapMarker.lodgingMapMarkerText);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getMarkerType() {
        return this.markerType;
    }

    public int hashCode() {
        Card card = this.card;
        int iHashCode = (card == null ? 0 : card.hashCode()) * 31;
        qn0 qn0Var = this.markerStatus;
        return ((((((((iHashCode + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31) + this.markerPosition.hashCode()) * 31) + this.markerIconType.hashCode()) * 31) + this.markerType.hashCode()) * 31) + this.lodgingMapMarkerText.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingMapMarker(card=" + this.card + ", markerStatus=" + this.markerStatus + ", markerPosition=" + this.markerPosition + ", markerIconType=" + this.markerIconType + ", markerType=" + this.markerType + ", lodgingMapMarkerText=" + this.lodgingMapMarkerText + ")";
    }
}
