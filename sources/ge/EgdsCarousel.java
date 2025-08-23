package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import us.ValuePropBannerCardItem;

/* compiled from: EgdsCarousel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0019#\u001cB3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lge/z1;", "Lma/m0;", "", "carouselId", "", "Lge/z1$a;", "items", "Lge/z1$c;", "previousButton", "Lge/z1$b;", "nextButton", "<init>", "(Ljava/lang/String;Ljava/util/List;Lge/z1$c;Lge/z1$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lge/z1$c;", "()Lge/z1$c;", "g", "Lge/z1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/z1$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.z1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsCarousel implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String carouselId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PreviousButton previousButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final NextButton nextButton;

    /* compiled from: EgdsCarousel.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u001b\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b'\u0010.¨\u0006/"}, m122960d2 = {"Lge/z1$a;", "", "", "__typename", "Lge/q1;", "egdsCardCarouselItem", "Lge/i5;", "egdsMediaCarouselItem", "Lge/c;", "carouselButton", "Lge/j;", "discoverMoreItem", "Lus/u1;", "valuePropBannerCardItem", "Lge/yb;", "homeCarouselItem", "<init>", "(Ljava/lang/String;Lge/q1;Lge/i5;Lge/c;Lge/j;Lus/u1;Lge/yb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lge/q1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/q1;", "Lge/i5;", "d", "()Lge/i5;", "Lge/c;", "()Lge/c;", "e", "Lge/j;", "()Lge/j;", PhoneLaunchActivity.TAG, "Lus/u1;", "()Lus/u1;", "Lge/yb;", "()Lge/yb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.z1$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsCardCarouselItem egdsCardCarouselItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsMediaCarouselItem egdsMediaCarouselItem;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CarouselButton carouselButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final DiscoverMoreItem discoverMoreItem;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ValuePropBannerCardItem valuePropBannerCardItem;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final HomeCarouselItem homeCarouselItem;

        public Item(@NotNull String __typename, EgdsCardCarouselItem egdsCardCarouselItem, EgdsMediaCarouselItem egdsMediaCarouselItem, CarouselButton carouselButton, DiscoverMoreItem discoverMoreItem, ValuePropBannerCardItem valuePropBannerCardItem, HomeCarouselItem homeCarouselItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsCardCarouselItem = egdsCardCarouselItem;
            this.egdsMediaCarouselItem = egdsMediaCarouselItem;
            this.carouselButton = carouselButton;
            this.discoverMoreItem = discoverMoreItem;
            this.valuePropBannerCardItem = valuePropBannerCardItem;
            this.homeCarouselItem = homeCarouselItem;
        }

        /* renamed from: a, reason: from getter */
        public final CarouselButton getCarouselButton() {
            return this.carouselButton;
        }

        /* renamed from: b, reason: from getter */
        public final DiscoverMoreItem getDiscoverMoreItem() {
            return this.discoverMoreItem;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsCardCarouselItem getEgdsCardCarouselItem() {
            return this.egdsCardCarouselItem;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsMediaCarouselItem getEgdsMediaCarouselItem() {
            return this.egdsMediaCarouselItem;
        }

        /* renamed from: e, reason: from getter */
        public final HomeCarouselItem getHomeCarouselItem() {
            return this.homeCarouselItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.egdsCardCarouselItem, item.egdsCardCarouselItem) && Intrinsics.m123810e(this.egdsMediaCarouselItem, item.egdsMediaCarouselItem) && Intrinsics.m123810e(this.carouselButton, item.carouselButton) && Intrinsics.m123810e(this.discoverMoreItem, item.discoverMoreItem) && Intrinsics.m123810e(this.valuePropBannerCardItem, item.valuePropBannerCardItem) && Intrinsics.m123810e(this.homeCarouselItem, item.homeCarouselItem);
        }

        /* renamed from: f, reason: from getter */
        public final ValuePropBannerCardItem getValuePropBannerCardItem() {
            return this.valuePropBannerCardItem;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsCardCarouselItem egdsCardCarouselItem = this.egdsCardCarouselItem;
            int iHashCode2 = (iHashCode + (egdsCardCarouselItem == null ? 0 : egdsCardCarouselItem.hashCode())) * 31;
            EgdsMediaCarouselItem egdsMediaCarouselItem = this.egdsMediaCarouselItem;
            int iHashCode3 = (iHashCode2 + (egdsMediaCarouselItem == null ? 0 : egdsMediaCarouselItem.hashCode())) * 31;
            CarouselButton carouselButton = this.carouselButton;
            int iHashCode4 = (iHashCode3 + (carouselButton == null ? 0 : carouselButton.hashCode())) * 31;
            DiscoverMoreItem discoverMoreItem = this.discoverMoreItem;
            int iHashCode5 = (iHashCode4 + (discoverMoreItem == null ? 0 : discoverMoreItem.hashCode())) * 31;
            ValuePropBannerCardItem valuePropBannerCardItem = this.valuePropBannerCardItem;
            int iHashCode6 = (iHashCode5 + (valuePropBannerCardItem == null ? 0 : valuePropBannerCardItem.hashCode())) * 31;
            HomeCarouselItem homeCarouselItem = this.homeCarouselItem;
            return iHashCode6 + (homeCarouselItem != null ? homeCarouselItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", egdsCardCarouselItem=" + this.egdsCardCarouselItem + ", egdsMediaCarouselItem=" + this.egdsMediaCarouselItem + ", carouselButton=" + this.carouselButton + ", discoverMoreItem=" + this.discoverMoreItem + ", valuePropBannerCardItem=" + this.valuePropBannerCardItem + ", homeCarouselItem=" + this.homeCarouselItem + ")";
        }
    }

    /* compiled from: EgdsCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/z1$b;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.z1$b, reason: from toString */
    public static final /* data */ class NextButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public NextButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            return Intrinsics.m123810e(this.__typename, nextButton.__typename) && Intrinsics.m123810e(this.egdsButton, nextButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EgdsCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/z1$c;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.z1$c, reason: from toString */
    public static final /* data */ class PreviousButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public PreviousButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof PreviousButton)) {
                return false;
            }
            PreviousButton previousButton = (PreviousButton) other;
            return Intrinsics.m123810e(this.__typename, previousButton.__typename) && Intrinsics.m123810e(this.egdsButton, previousButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreviousButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    public EgdsCarousel(String str, @NotNull List<Item> items, PreviousButton previousButton, NextButton nextButton) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.carouselId = str;
        this.items = items;
        this.previousButton = previousButton;
        this.nextButton = nextButton;
    }

    /* renamed from: a, reason: from getter */
    public final String getCarouselId() {
        return this.carouselId;
    }

    @NotNull
    /* renamed from: b */
    public final List<Item> m88544b() {
        return this.items;
    }

    /* renamed from: c, reason: from getter */
    public final NextButton getNextButton() {
        return this.nextButton;
    }

    /* renamed from: d, reason: from getter */
    public final PreviousButton getPreviousButton() {
        return this.previousButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsCarousel)) {
            return false;
        }
        EgdsCarousel egdsCarousel = (EgdsCarousel) other;
        return Intrinsics.m123810e(this.carouselId, egdsCarousel.carouselId) && Intrinsics.m123810e(this.items, egdsCarousel.items) && Intrinsics.m123810e(this.previousButton, egdsCarousel.previousButton) && Intrinsics.m123810e(this.nextButton, egdsCarousel.nextButton);
    }

    public int hashCode() {
        String str = this.carouselId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode()) * 31;
        PreviousButton previousButton = this.previousButton;
        int iHashCode2 = (iHashCode + (previousButton == null ? 0 : previousButton.hashCode())) * 31;
        NextButton nextButton = this.nextButton;
        return iHashCode2 + (nextButton != null ? nextButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsCarousel(carouselId=" + this.carouselId + ", items=" + this.items + ", previousButton=" + this.previousButton + ", nextButton=" + this.nextButton + ")";
    }
}
