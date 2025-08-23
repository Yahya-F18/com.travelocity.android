package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateButton;
import p378kc.AffiliatesImpressionAnalyticEvent;

/* compiled from: AffiliatesTravelShopRecommendationSection.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001d!$\u001b\u001fBC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001b\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,¨\u0006-"}, m122960d2 = {"Lfc/r1;", "Lma/m0;", "Lfc/r1$a;", "dismissButton", "", "Lfc/r1$b;", "impressionAnalytics", "Lfc/r1$c;", "picks", "Lfc/r1$d;", "shareButton", "", "title", "Lfc/r1$e;", "viewMoreShopsCard", "<init>", "(Lfc/r1$a;Ljava/util/List;Ljava/util/List;Lfc/r1$d;Ljava/lang/String;Lfc/r1$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfc/r1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/r1$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lfc/r1$d;", "()Lfc/r1$d;", "h", "Ljava/lang/String;", "i", "Lfc/r1$e;", "()Lfc/r1$e;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.r1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTravelShopRecommendationSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DismissButton dismissButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pick> picks;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareButton shareButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewMoreShopsCard viewMoreShopsCard;

    /* compiled from: AffiliatesTravelShopRecommendationSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r1$a;", "", "", "__typename", "Lkc/f;", "affiliateButton", "<init>", "(Ljava/lang/String;Lkc/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/f;", "()Lkc/f;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r1$a, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateButton affiliateButton;

        public DismissButton(@NotNull String __typename, @NotNull AffiliateButton affiliateButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateButton, "affiliateButton");
            this.__typename = __typename;
            this.affiliateButton = affiliateButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateButton getAffiliateButton() {
            return this.affiliateButton;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.affiliateButton, dismissButton.affiliateButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", affiliateButton=" + this.affiliateButton + ")";
        }
    }

    /* compiled from: AffiliatesTravelShopRecommendationSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r1$b;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r1$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesImpressionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesTravelShopRecommendationSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r1$c;", "", "", "__typename", "Lfc/s3;", "affiliatesTravelerShopCard", "<init>", "(Ljava/lang/String;Lfc/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/s3;", "()Lfc/s3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r1$c, reason: from toString */
    public static final /* data */ class Pick {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesTravelerShopCard affiliatesTravelerShopCard;

        public Pick(@NotNull String __typename, AffiliatesTravelerShopCard affiliatesTravelerShopCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesTravelerShopCard = affiliatesTravelerShopCard;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesTravelerShopCard getAffiliatesTravelerShopCard() {
            return this.affiliatesTravelerShopCard;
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
            if (!(other instanceof Pick)) {
                return false;
            }
            Pick pick = (Pick) other;
            return Intrinsics.m123810e(this.__typename, pick.__typename) && Intrinsics.m123810e(this.affiliatesTravelerShopCard, pick.affiliatesTravelerShopCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesTravelerShopCard affiliatesTravelerShopCard = this.affiliatesTravelerShopCard;
            return iHashCode + (affiliatesTravelerShopCard == null ? 0 : affiliatesTravelerShopCard.hashCode());
        }

        @NotNull
        public String toString() {
            return "Pick(__typename=" + this.__typename + ", affiliatesTravelerShopCard=" + this.affiliatesTravelerShopCard + ")";
        }
    }

    /* compiled from: AffiliatesTravelShopRecommendationSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r1$d;", "", "", "__typename", "Lkc/f;", "affiliateButton", "<init>", "(Ljava/lang/String;Lkc/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/f;", "()Lkc/f;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r1$d, reason: from toString */
    public static final /* data */ class ShareButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateButton affiliateButton;

        public ShareButton(@NotNull String __typename, @NotNull AffiliateButton affiliateButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateButton, "affiliateButton");
            this.__typename = __typename;
            this.affiliateButton = affiliateButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateButton getAffiliateButton() {
            return this.affiliateButton;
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
            if (!(other instanceof ShareButton)) {
                return false;
            }
            ShareButton shareButton = (ShareButton) other;
            return Intrinsics.m123810e(this.__typename, shareButton.__typename) && Intrinsics.m123810e(this.affiliateButton, shareButton.affiliateButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareButton(__typename=" + this.__typename + ", affiliateButton=" + this.affiliateButton + ")";
        }
    }

    /* compiled from: AffiliatesTravelShopRecommendationSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r1$e;", "", "", "__typename", "Lfc/l5;", "affiliatesViewMoreShopsCard", "<init>", "(Ljava/lang/String;Lfc/l5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/l5;", "()Lfc/l5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r1$e, reason: from toString */
    public static final /* data */ class ViewMoreShopsCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesViewMoreShopsCard affiliatesViewMoreShopsCard;

        public ViewMoreShopsCard(@NotNull String __typename, @NotNull AffiliatesViewMoreShopsCard affiliatesViewMoreShopsCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesViewMoreShopsCard, "affiliatesViewMoreShopsCard");
            this.__typename = __typename;
            this.affiliatesViewMoreShopsCard = affiliatesViewMoreShopsCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesViewMoreShopsCard getAffiliatesViewMoreShopsCard() {
            return this.affiliatesViewMoreShopsCard;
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
            if (!(other instanceof ViewMoreShopsCard)) {
                return false;
            }
            ViewMoreShopsCard viewMoreShopsCard = (ViewMoreShopsCard) other;
            return Intrinsics.m123810e(this.__typename, viewMoreShopsCard.__typename) && Intrinsics.m123810e(this.affiliatesViewMoreShopsCard, viewMoreShopsCard.affiliatesViewMoreShopsCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesViewMoreShopsCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewMoreShopsCard(__typename=" + this.__typename + ", affiliatesViewMoreShopsCard=" + this.affiliatesViewMoreShopsCard + ")";
        }
    }

    public AffiliatesTravelShopRecommendationSection(@NotNull DismissButton dismissButton, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull List<Pick> picks, @NotNull ShareButton shareButton, @NotNull String title, @NotNull ViewMoreShopsCard viewMoreShopsCard) {
        Intrinsics.checkNotNullParameter(dismissButton, "dismissButton");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(picks, "picks");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewMoreShopsCard, "viewMoreShopsCard");
        this.dismissButton = dismissButton;
        this.impressionAnalytics = impressionAnalytics;
        this.picks = picks;
        this.shareButton = shareButton;
        this.title = title;
        this.viewMoreShopsCard = viewMoreShopsCard;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DismissButton getDismissButton() {
        return this.dismissButton;
    }

    @NotNull
    /* renamed from: b */
    public final List<ImpressionAnalytic> m79800b() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<Pick> m79801c() {
        return this.picks;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ShareButton getShareButton() {
        return this.shareButton;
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
        if (!(other instanceof AffiliatesTravelShopRecommendationSection)) {
            return false;
        }
        AffiliatesTravelShopRecommendationSection affiliatesTravelShopRecommendationSection = (AffiliatesTravelShopRecommendationSection) other;
        return Intrinsics.m123810e(this.dismissButton, affiliatesTravelShopRecommendationSection.dismissButton) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesTravelShopRecommendationSection.impressionAnalytics) && Intrinsics.m123810e(this.picks, affiliatesTravelShopRecommendationSection.picks) && Intrinsics.m123810e(this.shareButton, affiliatesTravelShopRecommendationSection.shareButton) && Intrinsics.m123810e(this.title, affiliatesTravelShopRecommendationSection.title) && Intrinsics.m123810e(this.viewMoreShopsCard, affiliatesTravelShopRecommendationSection.viewMoreShopsCard);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ViewMoreShopsCard getViewMoreShopsCard() {
        return this.viewMoreShopsCard;
    }

    public int hashCode() {
        return (((((((((this.dismissButton.hashCode() * 31) + this.impressionAnalytics.hashCode()) * 31) + this.picks.hashCode()) * 31) + this.shareButton.hashCode()) * 31) + this.title.hashCode()) * 31) + this.viewMoreShopsCard.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesTravelShopRecommendationSection(dismissButton=" + this.dismissButton + ", impressionAnalytics=" + this.impressionAnalytics + ", picks=" + this.picks + ", shareButton=" + this.shareButton + ", title=" + this.title + ", viewMoreShopsCard=" + this.viewMoreShopsCard + ")";
    }
}
