package ac;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesPagingButton;

/* compiled from: AffiliatesCuratedTripLodgingCarouselFragment.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001d!\u0019'B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0019\u0010%R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e¨\u0006("}, m122960d2 = {"Lac/p1;", "Lma/m0;", "", "title", "", "Lac/p1$a;", "impressionAnalytics", "Lac/p1$c;", "nextButton", "Lac/p1$d;", "previousButton", "Lac/p1$b;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Lac/p1$c;Lac/p1$d;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lac/p1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lac/p1$c;", "g", "Lac/p1$d;", "()Lac/p1$d;", "h", "b", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.p1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesCuratedTripLodgingCarouselFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final NextButton nextButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final PreviousButton previousButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* compiled from: AffiliatesCuratedTripLodgingCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lac/p1$a;", "", "", "__typename", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "eventName", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.p1$a, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull String eventVersion, @NotNull String eventName, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.__typename = __typename;
            this.eventVersion = eventVersion;
            this.eventName = eventName;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.eventVersion, impressionAnalytic.eventVersion) && Intrinsics.m123810e(this.eventName, impressionAnalytic.eventName) && Intrinsics.m123810e(this.payload, impressionAnalytic.payload);
        }

        public int hashCode() {
            return (((((this.__typename.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", eventVersion=" + this.eventVersion + ", eventName=" + this.eventName + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/p1$b;", "", "", "__typename", "Lac/v1;", "affiliatesCuratedTripLodgingItemFragment", "<init>", "(Ljava/lang/String;Lac/v1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/v1;", "()Lac/v1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.p1$b, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment;

        public Item(@NotNull String __typename, AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesCuratedTripLodgingItemFragment = affiliatesCuratedTripLodgingItemFragment;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesCuratedTripLodgingItemFragment getAffiliatesCuratedTripLodgingItemFragment() {
            return this.affiliatesCuratedTripLodgingItemFragment;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.affiliatesCuratedTripLodgingItemFragment, item.affiliatesCuratedTripLodgingItemFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment = this.affiliatesCuratedTripLodgingItemFragment;
            return iHashCode + (affiliatesCuratedTripLodgingItemFragment == null ? 0 : affiliatesCuratedTripLodgingItemFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", affiliatesCuratedTripLodgingItemFragment=" + this.affiliatesCuratedTripLodgingItemFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/p1$c;", "", "", "__typename", "Lkc/vk;", "affiliatesPagingButton", "<init>", "(Ljava/lang/String;Lkc/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/vk;", "()Lkc/vk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.p1$c, reason: from toString */
    public static final /* data */ class NextButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesPagingButton affiliatesPagingButton;

        public NextButton(@NotNull String __typename, @NotNull AffiliatesPagingButton affiliatesPagingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesPagingButton, "affiliatesPagingButton");
            this.__typename = __typename;
            this.affiliatesPagingButton = affiliatesPagingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesPagingButton getAffiliatesPagingButton() {
            return this.affiliatesPagingButton;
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
            return Intrinsics.m123810e(this.__typename, nextButton.__typename) && Intrinsics.m123810e(this.affiliatesPagingButton, nextButton.affiliatesPagingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesPagingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextButton(__typename=" + this.__typename + ", affiliatesPagingButton=" + this.affiliatesPagingButton + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/p1$d;", "", "", "__typename", "Lkc/vk;", "affiliatesPagingButton", "<init>", "(Ljava/lang/String;Lkc/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/vk;", "()Lkc/vk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.p1$d, reason: from toString */
    public static final /* data */ class PreviousButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesPagingButton affiliatesPagingButton;

        public PreviousButton(@NotNull String __typename, @NotNull AffiliatesPagingButton affiliatesPagingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesPagingButton, "affiliatesPagingButton");
            this.__typename = __typename;
            this.affiliatesPagingButton = affiliatesPagingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesPagingButton getAffiliatesPagingButton() {
            return this.affiliatesPagingButton;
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
            return Intrinsics.m123810e(this.__typename, previousButton.__typename) && Intrinsics.m123810e(this.affiliatesPagingButton, previousButton.affiliatesPagingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesPagingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreviousButton(__typename=" + this.__typename + ", affiliatesPagingButton=" + this.affiliatesPagingButton + ")";
        }
    }

    public AffiliatesCuratedTripLodgingCarouselFragment(@NotNull String title, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull NextButton nextButton, @NotNull PreviousButton previousButton, @NotNull List<Item> items) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(nextButton, "nextButton");
        Intrinsics.checkNotNullParameter(previousButton, "previousButton");
        Intrinsics.checkNotNullParameter(items, "items");
        this.title = title;
        this.impressionAnalytics = impressionAnalytics;
        this.nextButton = nextButton;
        this.previousButton = previousButton;
        this.items = items;
    }

    @NotNull
    /* renamed from: a */
    public final List<ImpressionAnalytic> m1738a() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<Item> m1739b() {
        return this.items;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final NextButton getNextButton() {
        return this.nextButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PreviousButton getPreviousButton() {
        return this.previousButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCuratedTripLodgingCarouselFragment)) {
            return false;
        }
        AffiliatesCuratedTripLodgingCarouselFragment affiliatesCuratedTripLodgingCarouselFragment = (AffiliatesCuratedTripLodgingCarouselFragment) other;
        return Intrinsics.m123810e(this.title, affiliatesCuratedTripLodgingCarouselFragment.title) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesCuratedTripLodgingCarouselFragment.impressionAnalytics) && Intrinsics.m123810e(this.nextButton, affiliatesCuratedTripLodgingCarouselFragment.nextButton) && Intrinsics.m123810e(this.previousButton, affiliatesCuratedTripLodgingCarouselFragment.previousButton) && Intrinsics.m123810e(this.items, affiliatesCuratedTripLodgingCarouselFragment.items);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.impressionAnalytics.hashCode()) * 31) + this.nextButton.hashCode()) * 31) + this.previousButton.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCuratedTripLodgingCarouselFragment(title=" + this.title + ", impressionAnalytics=" + this.impressionAnalytics + ", nextButton=" + this.nextButton + ", previousButton=" + this.previousButton + ", items=" + this.items + ")";
    }
}
