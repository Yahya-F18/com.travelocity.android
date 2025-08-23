package com.expedia.cars.data.details;

import com.expedia.cars.data.feedback.UserFeedback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003Jk\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006,"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarReviewDialogContent;", "", "description", "", "disclaimerTitle", "disclaimerTextList", "", "totalRatings", "reviewBreakdown", "Lcom/expedia/cars/data/details/ReviewBreakdown;", "userFeedback", "Lcom/expedia/cars/data/feedback/UserFeedback;", "disclaimerTitleAction", "Lcom/expedia/cars/data/details/CarActionableItem;", "disclaimerUrlAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/expedia/cars/data/feedback/UserFeedback;Lcom/expedia/cars/data/details/CarActionableItem;Lcom/expedia/cars/data/details/CarActionableItem;)V", "getDescription", "()Ljava/lang/String;", "getDisclaimerTitle", "getDisclaimerTextList", "()Ljava/util/List;", "getTotalRatings", "getReviewBreakdown", "getUserFeedback", "()Lcom/expedia/cars/data/feedback/UserFeedback;", "getDisclaimerTitleAction", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getDisclaimerUrlAction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarReviewDialogContent {
    public static final int $stable = 8;

    @NotNull
    private final String description;
    private final List<String> disclaimerTextList;

    @NotNull
    private final String disclaimerTitle;
    private final CarActionableItem disclaimerTitleAction;
    private final CarActionableItem disclaimerUrlAction;

    @NotNull
    private final List<ReviewBreakdown> reviewBreakdown;

    @NotNull
    private final String totalRatings;

    @NotNull
    private final UserFeedback userFeedback;

    public CarReviewDialogContent(@NotNull String description, @NotNull String disclaimerTitle, List<String> list, @NotNull String totalRatings, @NotNull List<ReviewBreakdown> reviewBreakdown, @NotNull UserFeedback userFeedback, CarActionableItem carActionableItem, CarActionableItem carActionableItem2) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(disclaimerTitle, "disclaimerTitle");
        Intrinsics.checkNotNullParameter(totalRatings, "totalRatings");
        Intrinsics.checkNotNullParameter(reviewBreakdown, "reviewBreakdown");
        Intrinsics.checkNotNullParameter(userFeedback, "userFeedback");
        this.description = description;
        this.disclaimerTitle = disclaimerTitle;
        this.disclaimerTextList = list;
        this.totalRatings = totalRatings;
        this.reviewBreakdown = reviewBreakdown;
        this.userFeedback = userFeedback;
        this.disclaimerTitleAction = carActionableItem;
        this.disclaimerUrlAction = carActionableItem2;
    }

    public static /* synthetic */ CarReviewDialogContent copy$default(CarReviewDialogContent carReviewDialogContent, String str, String str2, List list, String str3, List list2, UserFeedback userFeedback, CarActionableItem carActionableItem, CarActionableItem carActionableItem2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carReviewDialogContent.description;
        }
        if ((i14 & 2) != 0) {
            str2 = carReviewDialogContent.disclaimerTitle;
        }
        if ((i14 & 4) != 0) {
            list = carReviewDialogContent.disclaimerTextList;
        }
        if ((i14 & 8) != 0) {
            str3 = carReviewDialogContent.totalRatings;
        }
        if ((i14 & 16) != 0) {
            list2 = carReviewDialogContent.reviewBreakdown;
        }
        if ((i14 & 32) != 0) {
            userFeedback = carReviewDialogContent.userFeedback;
        }
        if ((i14 & 64) != 0) {
            carActionableItem = carReviewDialogContent.disclaimerTitleAction;
        }
        if ((i14 & 128) != 0) {
            carActionableItem2 = carReviewDialogContent.disclaimerUrlAction;
        }
        CarActionableItem carActionableItem3 = carActionableItem;
        CarActionableItem carActionableItem4 = carActionableItem2;
        List list3 = list2;
        UserFeedback userFeedback2 = userFeedback;
        return carReviewDialogContent.copy(str, str2, list, str3, list3, userFeedback2, carActionableItem3, carActionableItem4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDisclaimerTitle() {
        return this.disclaimerTitle;
    }

    public final List<String> component3() {
        return this.disclaimerTextList;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTotalRatings() {
        return this.totalRatings;
    }

    @NotNull
    public final List<ReviewBreakdown> component5() {
        return this.reviewBreakdown;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final UserFeedback getUserFeedback() {
        return this.userFeedback;
    }

    /* renamed from: component7, reason: from getter */
    public final CarActionableItem getDisclaimerTitleAction() {
        return this.disclaimerTitleAction;
    }

    /* renamed from: component8, reason: from getter */
    public final CarActionableItem getDisclaimerUrlAction() {
        return this.disclaimerUrlAction;
    }

    @NotNull
    public final CarReviewDialogContent copy(@NotNull String description, @NotNull String disclaimerTitle, List<String> disclaimerTextList, @NotNull String totalRatings, @NotNull List<ReviewBreakdown> reviewBreakdown, @NotNull UserFeedback userFeedback, CarActionableItem disclaimerTitleAction, CarActionableItem disclaimerUrlAction) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(disclaimerTitle, "disclaimerTitle");
        Intrinsics.checkNotNullParameter(totalRatings, "totalRatings");
        Intrinsics.checkNotNullParameter(reviewBreakdown, "reviewBreakdown");
        Intrinsics.checkNotNullParameter(userFeedback, "userFeedback");
        return new CarReviewDialogContent(description, disclaimerTitle, disclaimerTextList, totalRatings, reviewBreakdown, userFeedback, disclaimerTitleAction, disclaimerUrlAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarReviewDialogContent)) {
            return false;
        }
        CarReviewDialogContent carReviewDialogContent = (CarReviewDialogContent) other;
        return Intrinsics.m123810e(this.description, carReviewDialogContent.description) && Intrinsics.m123810e(this.disclaimerTitle, carReviewDialogContent.disclaimerTitle) && Intrinsics.m123810e(this.disclaimerTextList, carReviewDialogContent.disclaimerTextList) && Intrinsics.m123810e(this.totalRatings, carReviewDialogContent.totalRatings) && Intrinsics.m123810e(this.reviewBreakdown, carReviewDialogContent.reviewBreakdown) && Intrinsics.m123810e(this.userFeedback, carReviewDialogContent.userFeedback) && Intrinsics.m123810e(this.disclaimerTitleAction, carReviewDialogContent.disclaimerTitleAction) && Intrinsics.m123810e(this.disclaimerUrlAction, carReviewDialogContent.disclaimerUrlAction);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final List<String> getDisclaimerTextList() {
        return this.disclaimerTextList;
    }

    @NotNull
    public final String getDisclaimerTitle() {
        return this.disclaimerTitle;
    }

    public final CarActionableItem getDisclaimerTitleAction() {
        return this.disclaimerTitleAction;
    }

    public final CarActionableItem getDisclaimerUrlAction() {
        return this.disclaimerUrlAction;
    }

    @NotNull
    public final List<ReviewBreakdown> getReviewBreakdown() {
        return this.reviewBreakdown;
    }

    @NotNull
    public final String getTotalRatings() {
        return this.totalRatings;
    }

    @NotNull
    public final UserFeedback getUserFeedback() {
        return this.userFeedback;
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + this.disclaimerTitle.hashCode()) * 31;
        List<String> list = this.disclaimerTextList;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.totalRatings.hashCode()) * 31) + this.reviewBreakdown.hashCode()) * 31) + this.userFeedback.hashCode()) * 31;
        CarActionableItem carActionableItem = this.disclaimerTitleAction;
        int iHashCode3 = (iHashCode2 + (carActionableItem == null ? 0 : carActionableItem.hashCode())) * 31;
        CarActionableItem carActionableItem2 = this.disclaimerUrlAction;
        return iHashCode3 + (carActionableItem2 != null ? carActionableItem2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarReviewDialogContent(description=" + this.description + ", disclaimerTitle=" + this.disclaimerTitle + ", disclaimerTextList=" + this.disclaimerTextList + ", totalRatings=" + this.totalRatings + ", reviewBreakdown=" + this.reviewBreakdown + ", userFeedback=" + this.userFeedback + ", disclaimerTitleAction=" + this.disclaimerTitleAction + ", disclaimerUrlAction=" + this.disclaimerUrlAction + ")";
    }
}
