package com.expedia.bookings.reviews.recycler.adapter;

import com.expedia.bookings.analytics.ClickAnalytics;
import com.expedia.bookings.reviews.viewmodel.ReviewDisclaimerPopUpViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsHeaderViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "", "reviewDisclaimerPopUpViewModel", "Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "getReviewDisclaimerPopUpViewModel", "()Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "trackClickEvent", "", "analytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "getMoreInfoTriggerAccessibilityText", "", PillElement.JSON_PROPERTY_LABEL, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface ReviewsHeaderViewModel {
    @NotNull
    String getMoreInfoTriggerAccessibilityText(@NotNull String label);

    @NotNull
    ReviewDisclaimerPopUpViewModel getReviewDisclaimerPopUpViewModel();

    void trackClickEvent(ClickAnalytics analytics);
}
