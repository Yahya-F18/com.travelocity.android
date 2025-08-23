package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsOverlayButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicCardCarouselFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001d B5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m122960d2 = {"Lte/v0;", "Lma/m0;", "", "Lte/v0$a;", "cards", "", "carouselId", "Lte/v0$b;", "nextButton", "Lte/v0$c;", "prevButton", "<init>", "(Ljava/util/List;Ljava/lang/String;Lte/v0$b;Lte/v0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Lte/v0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/v0$b;", "g", "Lte/v0$c;", "()Lte/v0$c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.v0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DynamicCardCarouselFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Card> cards;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String carouselId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final NextButton nextButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PrevButton prevButton;

    /* compiled from: DynamicCardCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lte/v0$a;", "", "", "cardPayload", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.v0$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String cardPayload;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String id;

        public Card(@NotNull String cardPayload, String str) {
            Intrinsics.checkNotNullParameter(cardPayload, "cardPayload");
            this.cardPayload = cardPayload;
            this.id = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCardPayload() {
            return this.cardPayload;
        }

        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.cardPayload, card.cardPayload) && Intrinsics.m123810e(this.id, card.id);
        }

        public int hashCode() {
            int iHashCode = this.cardPayload.hashCode() * 31;
            String str = this.id;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Card(cardPayload=" + this.cardPayload + ", id=" + this.id + ")";
        }
    }

    /* compiled from: DynamicCardCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/v0$b;", "", "", "__typename", "Lge/d6;", "egdsOverlayButton", "<init>", "(Ljava/lang/String;Lge/d6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d6;", "()Lge/d6;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.v0$b, reason: from toString */
    public static final /* data */ class NextButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsOverlayButton egdsOverlayButton;

        public NextButton(@NotNull String __typename, @NotNull EgdsOverlayButton egdsOverlayButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsOverlayButton, "egdsOverlayButton");
            this.__typename = __typename;
            this.egdsOverlayButton = egdsOverlayButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsOverlayButton getEgdsOverlayButton() {
            return this.egdsOverlayButton;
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
            if (!(other instanceof NextButton)) {
                return false;
            }
            NextButton nextButton = (NextButton) other;
            return Intrinsics.m123810e(this.__typename, nextButton.__typename) && Intrinsics.m123810e(this.egdsOverlayButton, nextButton.egdsOverlayButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsOverlayButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextButton(__typename=" + this.__typename + ", egdsOverlayButton=" + this.egdsOverlayButton + ")";
        }
    }

    /* compiled from: DynamicCardCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/v0$c;", "", "", "__typename", "Lge/d6;", "egdsOverlayButton", "<init>", "(Ljava/lang/String;Lge/d6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d6;", "()Lge/d6;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.v0$c, reason: from toString */
    public static final /* data */ class PrevButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsOverlayButton egdsOverlayButton;

        public PrevButton(@NotNull String __typename, @NotNull EgdsOverlayButton egdsOverlayButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsOverlayButton, "egdsOverlayButton");
            this.__typename = __typename;
            this.egdsOverlayButton = egdsOverlayButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsOverlayButton getEgdsOverlayButton() {
            return this.egdsOverlayButton;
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
            if (!(other instanceof PrevButton)) {
                return false;
            }
            PrevButton prevButton = (PrevButton) other;
            return Intrinsics.m123810e(this.__typename, prevButton.__typename) && Intrinsics.m123810e(this.egdsOverlayButton, prevButton.egdsOverlayButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsOverlayButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrevButton(__typename=" + this.__typename + ", egdsOverlayButton=" + this.egdsOverlayButton + ")";
        }
    }

    public DynamicCardCarouselFragment(List<Card> list, String str, NextButton nextButton, PrevButton prevButton) {
        this.cards = list;
        this.carouselId = str;
        this.nextButton = nextButton;
        this.prevButton = prevButton;
    }

    /* renamed from: a */
    public final List<Card> m226262a() {
        return this.cards;
    }

    /* renamed from: b, reason: from getter */
    public final String getCarouselId() {
        return this.carouselId;
    }

    /* renamed from: c, reason: from getter */
    public final NextButton getNextButton() {
        return this.nextButton;
    }

    /* renamed from: d, reason: from getter */
    public final PrevButton getPrevButton() {
        return this.prevButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicCardCarouselFragment)) {
            return false;
        }
        DynamicCardCarouselFragment dynamicCardCarouselFragment = (DynamicCardCarouselFragment) other;
        return Intrinsics.m123810e(this.cards, dynamicCardCarouselFragment.cards) && Intrinsics.m123810e(this.carouselId, dynamicCardCarouselFragment.carouselId) && Intrinsics.m123810e(this.nextButton, dynamicCardCarouselFragment.nextButton) && Intrinsics.m123810e(this.prevButton, dynamicCardCarouselFragment.prevButton);
    }

    public int hashCode() {
        List<Card> list = this.cards;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.carouselId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NextButton nextButton = this.nextButton;
        int iHashCode3 = (iHashCode2 + (nextButton == null ? 0 : nextButton.hashCode())) * 31;
        PrevButton prevButton = this.prevButton;
        return iHashCode3 + (prevButton != null ? prevButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicCardCarouselFragment(cards=" + this.cards + ", carouselId=" + this.carouselId + ", nextButton=" + this.nextButton + ", prevButton=" + this.prevButton + ")";
    }
}
