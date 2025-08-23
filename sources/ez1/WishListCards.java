package ez1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b!\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b#\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(¨\u0006)"}, m122960d2 = {"Lez1/k;", "", "Ldn/k2;", "analytics", "", "title", "subTitle", "superTitle", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "cardAction", "cardAnalytics", "placeID", "Lez1/i;", "userActionContent", "<init>", "(Ldn/k2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldn/k2;Ljava/lang/String;Lez1/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/k2;", "()Ldn/k2;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSubTitle", "d", "getSuperTitle", "e", "g", "h", "i", "Lez1/i;", "()Lez1/i;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.k, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class WishListCards {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String subTitle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String superTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String image;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String cardAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics cardAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String placeID;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final UserCardAction userActionContent;

    public WishListCards(DestinationRecommendationAnalytics destinationRecommendationAnalytics, String str, String str2, String str3, String str4, String str5, DestinationRecommendationAnalytics destinationRecommendationAnalytics2, String str6, UserCardAction c26133i) {
        this.analytics = destinationRecommendationAnalytics;
        this.title = str;
        this.subTitle = str2;
        this.superTitle = str3;
        this.image = str4;
        this.cardAction = str5;
        this.cardAnalytics = destinationRecommendationAnalytics2;
        this.placeID = str6;
        this.userActionContent = c26133i;
    }

    /* renamed from: a, reason: from getter */
    public final DestinationRecommendationAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getCardAction() {
        return this.cardAction;
    }

    /* renamed from: c, reason: from getter */
    public final DestinationRecommendationAnalytics getCardAnalytics() {
        return this.cardAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: e, reason: from getter */
    public final String getPlaceID() {
        return this.placeID;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishListCards)) {
            return false;
        }
        WishListCards wishListCards = (WishListCards) other;
        return Intrinsics.m123810e(this.analytics, wishListCards.analytics) && Intrinsics.m123810e(this.title, wishListCards.title) && Intrinsics.m123810e(this.subTitle, wishListCards.subTitle) && Intrinsics.m123810e(this.superTitle, wishListCards.superTitle) && Intrinsics.m123810e(this.image, wishListCards.image) && Intrinsics.m123810e(this.cardAction, wishListCards.cardAction) && Intrinsics.m123810e(this.cardAnalytics, wishListCards.cardAnalytics) && Intrinsics.m123810e(this.placeID, wishListCards.placeID) && Intrinsics.m123810e(this.userActionContent, wishListCards.userActionContent);
    }

    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: g, reason: from getter */
    public final UserCardAction getUserActionContent() {
        return this.userActionContent;
    }

    public int hashCode() {
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.analytics;
        int iHashCode = (destinationRecommendationAnalytics == null ? 0 : destinationRecommendationAnalytics.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.superTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardAction;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics2 = this.cardAnalytics;
        int iHashCode7 = (iHashCode6 + (destinationRecommendationAnalytics2 == null ? 0 : destinationRecommendationAnalytics2.hashCode())) * 31;
        String str6 = this.placeID;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UserCardAction c26133i = this.userActionContent;
        return iHashCode8 + (c26133i != null ? c26133i.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WishListCards(analytics=" + this.analytics + ", title=" + this.title + ", subTitle=" + this.subTitle + ", superTitle=" + this.superTitle + ", image=" + this.image + ", cardAction=" + this.cardAction + ", cardAnalytics=" + this.cardAnalytics + ", placeID=" + this.placeID + ", userActionContent=" + this.userActionContent + ")";
    }
}
