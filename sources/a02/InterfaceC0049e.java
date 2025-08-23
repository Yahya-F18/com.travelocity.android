package a02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import jo.DiscoveryItemsGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DiscoveryCarouselEvent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"La02/e;", "", "d", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La02/e$a;", "La02/e$b;", "La02/e$c;", "La02/e$d;", "La02/e$e;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a02.e */
/* loaded from: classes19.dex */
public interface InterfaceC0049e {

    /* compiled from: DiscoveryCarouselEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"La02/e$a;", "La02/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ljo/y5$a;", "card", "<init>", "(ILjo/y5$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljo/y5$a;", "()Ljo/y5$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.e$a, reason: from toString */
    public static final /* data */ class CardImageError implements InterfaceC0049e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryItemsGroup.Card card;

        public CardImageError(int i14, @NotNull DiscoveryItemsGroup.Card card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.index = i14;
            this.card = card;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryItemsGroup.Card getCard() {
            return this.card;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardImageError)) {
                return false;
            }
            CardImageError cardImageError = (CardImageError) other;
            return this.index == cardImageError.index && Intrinsics.m123810e(this.card, cardImageError.card);
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + this.card.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardImageError(index=" + this.index + ", card=" + this.card + ")";
        }
    }

    /* compiled from: DiscoveryCarouselEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"La02/e$b;", "La02/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ljo/y5$a;", "card", "<init>", "(ILjo/y5$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljo/y5$a;", "()Ljo/y5$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.e$b, reason: from toString */
    public static final /* data */ class CardImageLoaded implements InterfaceC0049e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryItemsGroup.Card card;

        public CardImageLoaded(int i14, @NotNull DiscoveryItemsGroup.Card card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.index = i14;
            this.card = card;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryItemsGroup.Card getCard() {
            return this.card;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardImageLoaded)) {
                return false;
            }
            CardImageLoaded cardImageLoaded = (CardImageLoaded) other;
            return this.index == cardImageLoaded.index && Intrinsics.m123810e(this.card, cardImageLoaded.card);
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + this.card.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardImageLoaded(index=" + this.index + ", card=" + this.card + ")";
        }
    }

    /* compiled from: DiscoveryCarouselEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"La02/e$c;", "La02/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ljo/y5$a;", "card", "<init>", "(ILjo/y5$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljo/y5$a;", "()Ljo/y5$a;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.e$c, reason: from toString */
    public static final /* data */ class CardLoaded implements InterfaceC0049e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryItemsGroup.Card card;

        public CardLoaded(int i14, @NotNull DiscoveryItemsGroup.Card card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.index = i14;
            this.card = card;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryItemsGroup.Card getCard() {
            return this.card;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardLoaded)) {
                return false;
            }
            CardLoaded cardLoaded = (CardLoaded) other;
            return this.index == cardLoaded.index && Intrinsics.m123810e(this.card, cardLoaded.card);
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + this.card.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardLoaded(index=" + this.index + ", card=" + this.card + ")";
        }
    }

    /* compiled from: DiscoveryCarouselEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"La02/e$d;", "La02/e;", "", "Ll2/h;", "heightDifferenceList", "cardWidth", "<init>", "(Ljava/util/List;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "F", "()F", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.e$d, reason: from toString */
    public static final /* data */ class LayoutRendered implements InterfaceC0049e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<C42759h> heightDifferenceList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float cardWidth;

        public /* synthetic */ LayoutRendered(List list, float f14, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, f14);
        }

        /* renamed from: a, reason: from getter */
        public final float getCardWidth() {
            return this.cardWidth;
        }

        @NotNull
        /* renamed from: b */
        public final List<C42759h> m137b() {
            return this.heightDifferenceList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LayoutRendered)) {
                return false;
            }
            LayoutRendered layoutRendered = (LayoutRendered) other;
            return Intrinsics.m123810e(this.heightDifferenceList, layoutRendered.heightDifferenceList) && C42759h.m134764r(this.cardWidth, layoutRendered.cardWidth);
        }

        public int hashCode() {
            return (this.heightDifferenceList.hashCode() * 31) + C42759h.m134765t(this.cardWidth);
        }

        @NotNull
        public String toString() {
            return "LayoutRendered(heightDifferenceList=" + this.heightDifferenceList + ", cardWidth=" + C42759h.m134766u(this.cardWidth) + ")";
        }

        public LayoutRendered(List<C42759h> heightDifferenceList, float f14) {
            Intrinsics.checkNotNullParameter(heightDifferenceList, "heightDifferenceList");
            this.heightDifferenceList = heightDifferenceList;
            this.cardWidth = f14;
        }
    }

    /* compiled from: DiscoveryCarouselEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"La02/e$e;", "La02/e;", "", "Ljo/y5$a;", "newCards", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.e$e, reason: from toString */
    public static final /* data */ class NewCardsProvided implements InterfaceC0049e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DiscoveryItemsGroup.Card> newCards;

        public NewCardsProvided(@NotNull List<DiscoveryItemsGroup.Card> newCards) {
            Intrinsics.checkNotNullParameter(newCards, "newCards");
            this.newCards = newCards;
        }

        @NotNull
        /* renamed from: a */
        public final List<DiscoveryItemsGroup.Card> m138a() {
            return this.newCards;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewCardsProvided) && Intrinsics.m123810e(this.newCards, ((NewCardsProvided) other).newCards);
        }

        public int hashCode() {
            return this.newCards.hashCode();
        }

        @NotNull
        public String toString() {
            return "NewCardsProvided(newCards=" + this.newCards + ")";
        }
    }
}
