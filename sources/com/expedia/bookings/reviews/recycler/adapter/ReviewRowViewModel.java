package com.expedia.bookings.reviews.recycler.adapter;

import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: ReviewRowViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0006J\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "", "Lcom/expedia/bookings/data/hotels/NewReview;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "", "getRatingWithDescription", "(Lcom/expedia/bookings/data/hotels/NewReview;)Ljava/lang/String;", "getAuthor", "getDate", "getContent", "getStayDuration", "getTranslateReviewCtaText", "Lvt3/a;", "translateReview", "(Lcom/expedia/bookings/data/hotels/NewReview;)Lvt3/a;", "getRatingAccessibilityLabel", PillElement.JSON_PROPERTY_LABEL, "getRatingAccessiblityText", "(Ljava/lang/String;)Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface ReviewRowViewModel {
    String getAuthor(@NotNull NewReview review);

    @NotNull
    String getContent(@NotNull NewReview review);

    String getDate(@NotNull NewReview review);

    String getRatingAccessibilityLabel(@NotNull NewReview review);

    @NotNull
    String getRatingAccessiblityText(@NotNull String label);

    @NotNull
    String getRatingWithDescription(@NotNull NewReview review);

    String getStayDuration(@NotNull NewReview review);

    String getTranslateReviewCtaText(@NotNull NewReview review);

    C78331a<String> translateReview(@NotNull NewReview review);
}
