package ub0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e60.TripsPlannedItemCard;
import e60.TripsUIBookedItemCard;
import e60.TripsUICanceledItemCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItemsSection.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001eB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lub0/g;", "Lma/m0;", "", "heading", "", "Lub0/g$b;", "cards", "Lub0/g$a;", "actionArea", "<init>", "(Ljava/lang/String;Ljava/util/List;Lub0/g$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lub0/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lub0/g$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ub0.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsItemsSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Card> cards;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ActionArea actionArea;

    /* compiled from: TripsItemsSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lub0/g$a;", "", "", "__typename", "Lub0/g0;", "tripsUIItemsSectionActionArea", "<init>", "(Ljava/lang/String;Lub0/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lub0/g0;", "()Lub0/g0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ub0.g$a, reason: from toString */
    public static final /* data */ class ActionArea {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItemsSectionActionArea tripsUIItemsSectionActionArea;

        public ActionArea(@NotNull String __typename, @NotNull TripsUIItemsSectionActionArea tripsUIItemsSectionActionArea) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItemsSectionActionArea, "tripsUIItemsSectionActionArea");
            this.__typename = __typename;
            this.tripsUIItemsSectionActionArea = tripsUIItemsSectionActionArea;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItemsSectionActionArea getTripsUIItemsSectionActionArea() {
            return this.tripsUIItemsSectionActionArea;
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
            if (!(other instanceof ActionArea)) {
                return false;
            }
            ActionArea actionArea = (ActionArea) other;
            return Intrinsics.m123810e(this.__typename, actionArea.__typename) && Intrinsics.m123810e(this.tripsUIItemsSectionActionArea, actionArea.tripsUIItemsSectionActionArea);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItemsSectionActionArea.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionArea(__typename=" + this.__typename + ", tripsUIItemsSectionActionArea=" + this.tripsUIItemsSectionActionArea + ")";
        }
    }

    /* compiled from: TripsItemsSection.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lub0/g$b;", "", "", "__typename", "Le60/e;", "tripsPlannedItemCard", "Le60/e0;", "tripsUIBookedItemCard", "Le60/r0;", "tripsUICanceledItemCard", "<init>", "(Ljava/lang/String;Le60/e;Le60/e0;Le60/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Le60/e;", "()Le60/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le60/e0;", "()Le60/e0;", "Le60/r0;", "()Le60/r0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ub0.g$b, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsPlannedItemCard tripsPlannedItemCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIBookedItemCard tripsUIBookedItemCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUICanceledItemCard tripsUICanceledItemCard;

        public Card(@NotNull String __typename, TripsPlannedItemCard tripsPlannedItemCard, TripsUIBookedItemCard tripsUIBookedItemCard, TripsUICanceledItemCard tripsUICanceledItemCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsPlannedItemCard = tripsPlannedItemCard;
            this.tripsUIBookedItemCard = tripsUIBookedItemCard;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.tripsPlannedItemCard, card.tripsPlannedItemCard) && Intrinsics.m123810e(this.tripsUIBookedItemCard, card.tripsUIBookedItemCard) && Intrinsics.m123810e(this.tripsUICanceledItemCard, card.tripsUICanceledItemCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsPlannedItemCard tripsPlannedItemCard = this.tripsPlannedItemCard;
            int iHashCode2 = (iHashCode + (tripsPlannedItemCard == null ? 0 : tripsPlannedItemCard.hashCode())) * 31;
            TripsUIBookedItemCard tripsUIBookedItemCard = this.tripsUIBookedItemCard;
            int iHashCode3 = (iHashCode2 + (tripsUIBookedItemCard == null ? 0 : tripsUIBookedItemCard.hashCode())) * 31;
            TripsUICanceledItemCard tripsUICanceledItemCard = this.tripsUICanceledItemCard;
            return iHashCode3 + (tripsUICanceledItemCard != null ? tripsUICanceledItemCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", tripsPlannedItemCard=" + this.tripsPlannedItemCard + ", tripsUIBookedItemCard=" + this.tripsUIBookedItemCard + ", tripsUICanceledItemCard=" + this.tripsUICanceledItemCard + ")";
        }
    }

    public TripsItemsSection(String str, @NotNull List<Card> cards, ActionArea actionArea) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.heading = str;
        this.cards = cards;
        this.actionArea = actionArea;
    }

    /* renamed from: a, reason: from getter */
    public final ActionArea getActionArea() {
        return this.actionArea;
    }

    @NotNull
    /* renamed from: b */
    public final List<Card> m236436b() {
        return this.cards;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsItemsSection)) {
            return false;
        }
        TripsItemsSection tripsItemsSection = (TripsItemsSection) other;
        return Intrinsics.m123810e(this.heading, tripsItemsSection.heading) && Intrinsics.m123810e(this.cards, tripsItemsSection.cards) && Intrinsics.m123810e(this.actionArea, tripsItemsSection.actionArea);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.cards.hashCode()) * 31;
        ActionArea actionArea = this.actionArea;
        return iHashCode + (actionArea != null ? actionArea.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsItemsSection(heading=" + this.heading + ", cards=" + this.cards + ", actionArea=" + this.actionArea + ")";
    }
}
