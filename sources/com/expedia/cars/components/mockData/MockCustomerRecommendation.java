package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarReviewDialogContent;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.Image;
import com.expedia.cars.data.details.ReviewBreakdown;
import com.expedia.cars.data.details.ReviewsSummary;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.data.feedback.FeedbackOption;
import com.expedia.cars.data.feedback.Option;
import com.expedia.cars.data.feedback.UserFeedback;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: MockCustomerRecommendation.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockCustomerRecommendation;", "", "<init>", "()V", "reviewSummary", "Lcom/expedia/cars/data/details/ReviewsSummary;", "hasDisclaimerUrlAction", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockCustomerRecommendation {
    public static final int $stable = 0;

    @NotNull
    public static final MockCustomerRecommendation INSTANCE = new MockCustomerRecommendation();

    private MockCustomerRecommendation() {
    }

    public static /* synthetic */ ReviewsSummary reviewSummary$default(MockCustomerRecommendation mockCustomerRecommendation, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return mockCustomerRecommendation.reviewSummary(z14);
    }

    @NotNull
    public final ReviewsSummary reviewSummary(boolean hasDisclaimerUrlAction) {
        List listM123518e = C41062e.m123518e("Our overall rating and percentage breakdown comes from customers who have rented a car with us at a particular supplier location. We publish all ratings, positive or negative. To keep the rating score relevant and updated for your upcoming trip, we archive ratings older than 12 months.");
        CarActionableItem carActionableItem = hasDisclaimerUrlAction ? new CarActionableItem(new Action(null, EnumC47048bv.f188802G, null), null, null, "Show how ratings are calculated", null) : null;
        List listM123530q = C41063f.m123530q(new ReviewBreakdown("Liked: Convenient location, easy to find", "Pick-up location", 97, "97%"), new ReviewBreakdown("Liked: Short wait time for vehicle pick-up", "Pick-up time", 90, "90%"), new ReviewBreakdown("Liked: Helpful, friendly staff", "Staff and service", 78, "78%"), new ReviewBreakdown("Liked: No additional fees charged", "Total rental price", 63, "63%"));
        EnumC47048bv enumC47048bv = EnumC47048bv.f188823l;
        UserFeedback userFeedback = new UserFeedback(C41063f.m123530q(new Option("Great! Any more feedback for us?", "Share feedback", new FeedbackOption(new Action(null, enumC47048bv, new CarAnalytics("", "", "")), null, null, "Yes", null, 20, null)), new Option("Sorry to hear that. Please tell us why this information is not useful to you", "Share feedback", new FeedbackOption(new Action(null, enumC47048bv, new CarAnalytics("", "", "")), null, null, "No", null, 20, null))), new CarActionableItem(new Action(null, enumC47048bv, new CarAnalytics("", "", "")), null, null, "Submit", new Url("/survey/post/", "https://www.directword.io/survey/post/")), "Great! Thank you for your feedback.", "Did you find this information useful?");
        EnumC47048bv enumC47048bv2 = EnumC47048bv.f188796A;
        return new ReviewsSummary(new CarReviewDialogContent("Best rated for convenient pick-up location and friendly customer service", "How are ratings calculated?", listM123518e, "127 ratings", listM123530q, userFeedback, new CarActionableItem(new Action("How ratings are caluclated", enumC47048bv2, new CarAnalytics("", "raings-calculated", "Car.CIS.raings.calculated")), new Icon("", "chevron_right", "", null, null), null, "127 ratings", null), carActionableItem), new CarActionableItem(new Action("See more details", enumC47048bv2, new CarAnalytics("", "cars-rtr-breakdown-see-more", "Car.CIS.RtrBreakdownModal.SeeMore")), new Icon("", "chevron_right", "", null, null), null, "127 ratings", null), "70% recommend", "Customer recommendations", C41062e.m123518e("Best rated for convenient pick-up location and friendly customer service"), new Image("Thrifty Rental Company", ""), null, 64, null);
    }
}
