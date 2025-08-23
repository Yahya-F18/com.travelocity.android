package com.expedia.cars.data.details;

import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J[\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u001d¨\u0006,"}, m122960d2 = {"Lcom/expedia/cars/data/details/ReviewsSummary;", "", "dialogContent", "Lcom/expedia/cars/data/details/CarReviewDialogContent;", "dialogTrigger", "Lcom/expedia/cars/data/details/CarActionableItem;", "recommendedText", "", "title", "topReviews", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/cars/data/details/Image;", "referrer", "<init>", "(Lcom/expedia/cars/data/details/CarReviewDialogContent;Lcom/expedia/cars/data/details/CarActionableItem;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/cars/data/details/Image;Ljava/lang/String;)V", "getDialogContent", "()Lcom/expedia/cars/data/details/CarReviewDialogContent;", "getDialogTrigger", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getRecommendedText", "()Ljava/lang/String;", "getTitle", "getTopReviews", "()Ljava/util/List;", "getImage", "()Lcom/expedia/cars/data/details/Image;", "getReferrer", "setReferrer", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ReviewsSummary {
    public static final int $stable = 8;
    private final CarReviewDialogContent dialogContent;
    private final CarActionableItem dialogTrigger;

    @NotNull
    private final Image image;

    @NotNull
    private final String recommendedText;
    private String referrer;

    @NotNull
    private final String title;

    @NotNull
    private final List<String> topReviews;

    public ReviewsSummary(CarReviewDialogContent carReviewDialogContent, CarActionableItem carActionableItem, @NotNull String recommendedText, @NotNull String title, @NotNull List<String> topReviews, @NotNull Image image, String str) {
        Intrinsics.checkNotNullParameter(recommendedText, "recommendedText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(topReviews, "topReviews");
        Intrinsics.checkNotNullParameter(image, "image");
        this.dialogContent = carReviewDialogContent;
        this.dialogTrigger = carActionableItem;
        this.recommendedText = recommendedText;
        this.title = title;
        this.topReviews = topReviews;
        this.image = image;
        this.referrer = str;
    }

    public static /* synthetic */ ReviewsSummary copy$default(ReviewsSummary reviewsSummary, CarReviewDialogContent carReviewDialogContent, CarActionableItem carActionableItem, String str, String str2, List list, Image image, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carReviewDialogContent = reviewsSummary.dialogContent;
        }
        if ((i14 & 2) != 0) {
            carActionableItem = reviewsSummary.dialogTrigger;
        }
        if ((i14 & 4) != 0) {
            str = reviewsSummary.recommendedText;
        }
        if ((i14 & 8) != 0) {
            str2 = reviewsSummary.title;
        }
        if ((i14 & 16) != 0) {
            list = reviewsSummary.topReviews;
        }
        if ((i14 & 32) != 0) {
            image = reviewsSummary.image;
        }
        if ((i14 & 64) != 0) {
            str3 = reviewsSummary.referrer;
        }
        Image image2 = image;
        String str4 = str3;
        List list2 = list;
        String str5 = str;
        return reviewsSummary.copy(carReviewDialogContent, carActionableItem, str5, str2, list2, image2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final CarReviewDialogContent getDialogContent() {
        return this.dialogContent;
    }

    /* renamed from: component2, reason: from getter */
    public final CarActionableItem getDialogTrigger() {
        return this.dialogTrigger;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRecommendedText() {
        return this.recommendedText;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> component5() {
        return this.topReviews;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* renamed from: component7, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    @NotNull
    public final ReviewsSummary copy(CarReviewDialogContent dialogContent, CarActionableItem dialogTrigger, @NotNull String recommendedText, @NotNull String title, @NotNull List<String> topReviews, @NotNull Image image, String referrer) {
        Intrinsics.checkNotNullParameter(recommendedText, "recommendedText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(topReviews, "topReviews");
        Intrinsics.checkNotNullParameter(image, "image");
        return new ReviewsSummary(dialogContent, dialogTrigger, recommendedText, title, topReviews, image, referrer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsSummary)) {
            return false;
        }
        ReviewsSummary reviewsSummary = (ReviewsSummary) other;
        return Intrinsics.m123810e(this.dialogContent, reviewsSummary.dialogContent) && Intrinsics.m123810e(this.dialogTrigger, reviewsSummary.dialogTrigger) && Intrinsics.m123810e(this.recommendedText, reviewsSummary.recommendedText) && Intrinsics.m123810e(this.title, reviewsSummary.title) && Intrinsics.m123810e(this.topReviews, reviewsSummary.topReviews) && Intrinsics.m123810e(this.image, reviewsSummary.image) && Intrinsics.m123810e(this.referrer, reviewsSummary.referrer);
    }

    public final CarReviewDialogContent getDialogContent() {
        return this.dialogContent;
    }

    public final CarActionableItem getDialogTrigger() {
        return this.dialogTrigger;
    }

    @NotNull
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    public final String getRecommendedText() {
        return this.recommendedText;
    }

    public final String getReferrer() {
        return this.referrer;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> getTopReviews() {
        return this.topReviews;
    }

    public int hashCode() {
        CarReviewDialogContent carReviewDialogContent = this.dialogContent;
        int iHashCode = (carReviewDialogContent == null ? 0 : carReviewDialogContent.hashCode()) * 31;
        CarActionableItem carActionableItem = this.dialogTrigger;
        int iHashCode2 = (((((((((iHashCode + (carActionableItem == null ? 0 : carActionableItem.hashCode())) * 31) + this.recommendedText.hashCode()) * 31) + this.title.hashCode()) * 31) + this.topReviews.hashCode()) * 31) + this.image.hashCode()) * 31;
        String str = this.referrer;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setReferrer(String str) {
        this.referrer = str;
    }

    @NotNull
    public String toString() {
        return "ReviewsSummary(dialogContent=" + this.dialogContent + ", dialogTrigger=" + this.dialogTrigger + ", recommendedText=" + this.recommendedText + ", title=" + this.title + ", topReviews=" + this.topReviews + ", image=" + this.image + ", referrer=" + this.referrer + ")";
    }

    public /* synthetic */ ReviewsSummary(CarReviewDialogContent carReviewDialogContent, CarActionableItem carActionableItem, String str, String str2, List list, Image image, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(carReviewDialogContent, carActionableItem, str, str2, list, image, (i14 & 64) != 0 ? null : str3);
    }
}
