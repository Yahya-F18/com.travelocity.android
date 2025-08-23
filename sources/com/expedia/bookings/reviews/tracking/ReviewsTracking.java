package com.expedia.bookings.reviews.tracking;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "", "trackFilterSelectClick", "", "filterId", "", "trackFilterApplyButtonClick", "trackFilterClearButtonClick", "trackFilterCancelButtonClick", "trackFilterClearAll", "trackTranslateClick", "error", "trackReviewsScreenLoad", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "trackReviewsErrors", "errorMessage", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface ReviewsTracking {
    void trackFilterApplyButtonClick(@NotNull String filterId);

    void trackFilterCancelButtonClick(@NotNull String filterId);

    void trackFilterClearAll();

    void trackFilterClearButtonClick(@NotNull String filterId);

    void trackFilterSelectClick(@NotNull String filterId);

    void trackReviewsErrors(@NotNull String errorMessage);

    void trackReviewsScreenLoad(@NotNull PageUsableData pageUsableData);

    void trackTranslateClick(String error);
}
