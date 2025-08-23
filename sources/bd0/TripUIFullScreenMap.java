package bd0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e60.TripsPlannedItemCard;
import e60.TripsUIBookedItemCard;
import e60.TripsUICanceledItemCard;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripUIFullScreenMap.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c\u001a\"(,BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010%\u001a\u0004\b(\u0010)R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#¨\u0006-"}, m122960d2 = {"Lbd0/l;", "Lma/m0;", "Lbd0/l$e;", "map", "Lbd0/l$d;", "impressionAnalytics", "", "Lbd0/l$a;", "cards", "Lbd0/l$b;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lbd0/l$c;", "enrichedCards", "<init>", "(Lbd0/l$e;Lbd0/l$d;Ljava/util/List;Lbd0/l$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbd0/l$e;", "e", "()Lbd0/l$e;", "Lbd0/l$d;", "()Lbd0/l$d;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "getCards$annotations", "()V", "g", "Lbd0/l$b;", "b", "()Lbd0/l$b;", "getCloseButton$annotations", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bd0.l, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripUIFullScreenMap implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map map;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Card> cards;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseButton closeButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<EnrichedCard> enrichedCards;

    /* compiled from: TripUIFullScreenMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbd0/l$a;", "", "", "__typename", "Lbd0/j0;", "tripsUIMapItemsCard", "<init>", "(Ljava/lang/String;Lbd0/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lbd0/j0;", "()Lbd0/j0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bd0.l$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIMapItemsCard tripsUIMapItemsCard;

        public Card(@NotNull String __typename, @NotNull TripsUIMapItemsCard tripsUIMapItemsCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIMapItemsCard, "tripsUIMapItemsCard");
            this.__typename = __typename;
            this.tripsUIMapItemsCard = tripsUIMapItemsCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIMapItemsCard getTripsUIMapItemsCard() {
            return this.tripsUIMapItemsCard;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.tripsUIMapItemsCard, card.tripsUIMapItemsCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIMapItemsCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", tripsUIMapItemsCard=" + this.tripsUIMapItemsCard + ")";
        }
    }

    /* compiled from: TripUIFullScreenMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbd0/l$b;", "", "", "__typename", "Lbd0/f0;", "tripsUICloseMapFloatingActionButton", "<init>", "(Ljava/lang/String;Lbd0/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lbd0/f0;", "()Lbd0/f0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bd0.l$b, reason: from toString */
    public static final /* data */ class CloseButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICloseMapFloatingActionButton tripsUICloseMapFloatingActionButton;

        public CloseButton(@NotNull String __typename, @NotNull TripsUICloseMapFloatingActionButton tripsUICloseMapFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICloseMapFloatingActionButton, "tripsUICloseMapFloatingActionButton");
            this.__typename = __typename;
            this.tripsUICloseMapFloatingActionButton = tripsUICloseMapFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICloseMapFloatingActionButton getTripsUICloseMapFloatingActionButton() {
            return this.tripsUICloseMapFloatingActionButton;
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
            if (!(other instanceof CloseButton)) {
                return false;
            }
            CloseButton closeButton = (CloseButton) other;
            return Intrinsics.m123810e(this.__typename, closeButton.__typename) && Intrinsics.m123810e(this.tripsUICloseMapFloatingActionButton, closeButton.tripsUICloseMapFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICloseMapFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButton(__typename=" + this.__typename + ", tripsUICloseMapFloatingActionButton=" + this.tripsUICloseMapFloatingActionButton + ")";
        }
    }

    /* compiled from: TripUIFullScreenMap.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbd0/l$c;", "", "", "__typename", "Le60/e;", "tripsPlannedItemCard", "Le60/e0;", "tripsUIBookedItemCard", "Le60/r0;", "tripsUICanceledItemCard", "<init>", "(Ljava/lang/String;Le60/e;Le60/e0;Le60/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Le60/e;", "()Le60/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le60/e0;", "()Le60/e0;", "Le60/r0;", "()Le60/r0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bd0.l$c, reason: from toString */
    public static final /* data */ class EnrichedCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsPlannedItemCard tripsPlannedItemCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIBookedItemCard tripsUIBookedItemCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUICanceledItemCard tripsUICanceledItemCard;

        public EnrichedCard(@NotNull String __typename, TripsPlannedItemCard c24145e, TripsUIBookedItemCard c24146e0, TripsUICanceledItemCard tripsUICanceledItemCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsPlannedItemCard = c24145e;
            this.tripsUIBookedItemCard = c24146e0;
            this.tripsUICanceledItemCard = tripsUICanceledItemCard;
        }

        /* renamed from: a, reason: from getter */
        public final TripsPlannedItemCard getTripsPlannedItemCard() {
            return this.tripsPlannedItemCard;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIBookedItemCard getTripsUIBookedItemCard() {
            return this.tripsUIBookedItemCard;
        }

        /* renamed from: c, reason: from getter */
        public final TripsUICanceledItemCard getTripsUICanceledItemCard() {
            return this.tripsUICanceledItemCard;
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
            if (!(other instanceof EnrichedCard)) {
                return false;
            }
            EnrichedCard enrichedCard = (EnrichedCard) other;
            return Intrinsics.m123810e(this.__typename, enrichedCard.__typename) && Intrinsics.m123810e(this.tripsPlannedItemCard, enrichedCard.tripsPlannedItemCard) && Intrinsics.m123810e(this.tripsUIBookedItemCard, enrichedCard.tripsUIBookedItemCard) && Intrinsics.m123810e(this.tripsUICanceledItemCard, enrichedCard.tripsUICanceledItemCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsPlannedItemCard c24145e = this.tripsPlannedItemCard;
            int iHashCode2 = (iHashCode + (c24145e == null ? 0 : c24145e.hashCode())) * 31;
            TripsUIBookedItemCard c24146e0 = this.tripsUIBookedItemCard;
            int iHashCode3 = (iHashCode2 + (c24146e0 == null ? 0 : c24146e0.hashCode())) * 31;
            TripsUICanceledItemCard tripsUICanceledItemCard = this.tripsUICanceledItemCard;
            return iHashCode3 + (tripsUICanceledItemCard != null ? tripsUICanceledItemCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EnrichedCard(__typename=" + this.__typename + ", tripsPlannedItemCard=" + this.tripsPlannedItemCard + ", tripsUIBookedItemCard=" + this.tripsUIBookedItemCard + ", tripsUICanceledItemCard=" + this.tripsUICanceledItemCard + ")";
        }
    }

    /* compiled from: TripUIFullScreenMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbd0/l$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bd0.l$d, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TripUIFullScreenMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbd0/l$e;", "", "", "__typename", "Lke/n0;", "egdsBasicMap", "<init>", "(Ljava/lang/String;Lke/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n0;", "()Lke/n0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bd0.l$e, reason: from toString */
    public static final /* data */ class Map {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicMap egdsBasicMap;

        public Map(@NotNull String __typename, @NotNull EgdsBasicMap egdsBasicMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicMap, "egdsBasicMap");
            this.__typename = __typename;
            this.egdsBasicMap = egdsBasicMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicMap getEgdsBasicMap() {
            return this.egdsBasicMap;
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
            if (!(other instanceof Map)) {
                return false;
            }
            Map map = (Map) other;
            return Intrinsics.m123810e(this.__typename, map.__typename) && Intrinsics.m123810e(this.egdsBasicMap, map.egdsBasicMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map(__typename=" + this.__typename + ", egdsBasicMap=" + this.egdsBasicMap + ")";
        }
    }

    public TripUIFullScreenMap(@NotNull Map map, ImpressionAnalytics impressionAnalytics, List<Card> list, @NotNull CloseButton closeButton, List<EnrichedCard> list2) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        this.map = map;
        this.impressionAnalytics = impressionAnalytics;
        this.cards = list;
        this.closeButton = closeButton;
        this.enrichedCards = list2;
    }

    /* renamed from: a */
    public final List<Card> m27804a() {
        return this.cards;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CloseButton getCloseButton() {
        return this.closeButton;
    }

    /* renamed from: c */
    public final List<EnrichedCard> m27806c() {
        return this.enrichedCards;
    }

    /* renamed from: d, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Map getMap() {
        return this.map;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripUIFullScreenMap)) {
            return false;
        }
        TripUIFullScreenMap tripUIFullScreenMap = (TripUIFullScreenMap) other;
        return Intrinsics.m123810e(this.map, tripUIFullScreenMap.map) && Intrinsics.m123810e(this.impressionAnalytics, tripUIFullScreenMap.impressionAnalytics) && Intrinsics.m123810e(this.cards, tripUIFullScreenMap.cards) && Intrinsics.m123810e(this.closeButton, tripUIFullScreenMap.closeButton) && Intrinsics.m123810e(this.enrichedCards, tripUIFullScreenMap.enrichedCards);
    }

    public int hashCode() {
        int iHashCode = this.map.hashCode() * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
        List<Card> list = this.cards;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.closeButton.hashCode()) * 31;
        List<EnrichedCard> list2 = this.enrichedCards;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripUIFullScreenMap(map=" + this.map + ", impressionAnalytics=" + this.impressionAnalytics + ", cards=" + this.cards + ", closeButton=" + this.closeButton + ", enrichedCards=" + this.enrichedCards + ")";
    }
}
