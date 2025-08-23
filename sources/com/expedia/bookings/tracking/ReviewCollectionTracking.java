package com.expedia.bookings.tracking;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewCollectionTracking.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\nJ-\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "", "logReviewCollectionFailed", "", "tuid", "", "throwable", "", "ctaLocation", "", "(Ljava/lang/Long;Ljava/lang/Throwable;Ljava/lang/String;)V", "logReviewCollectionLoaded", "items", "", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReviewCollectionTracking {

    /* compiled from: ReviewCollectionTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logReviewCollectionFailed$default(ReviewCollectionTracking reviewCollectionTracking, Long l14, Throwable th4, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logReviewCollectionFailed");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            reviewCollectionTracking.logReviewCollectionFailed(l14, th4, str);
        }

        public static /* synthetic */ void logReviewCollectionLoaded$default(ReviewCollectionTracking reviewCollectionTracking, Long l14, Integer num, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logReviewCollectionLoaded");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            reviewCollectionTracking.logReviewCollectionLoaded(l14, num, str);
        }
    }

    void logReviewCollectionFailed(Long tuid, @NotNull Throwable throwable, String ctaLocation);

    void logReviewCollectionLoaded(Long tuid, Integer items, String ctaLocation);
}
