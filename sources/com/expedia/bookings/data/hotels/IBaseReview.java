package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: IBaseReview.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/IBaseReview;", "", "titleText", "", "overallRating", "", "description", "reviewPostedTime", "Lorg/joda/time/DateTime;", "userDisplayNameText", "userLocationText", "reviewId", "contentLocaleText", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IBaseReview {
    @NotNull
    /* renamed from: contentLocaleText */
    String getLocale();

    @NotNull
    String description();

    int overallRating();

    @NotNull
    String reviewId();

    DateTime reviewPostedTime();

    @NotNull
    String titleText();

    @NotNull
    String userDisplayNameText();

    @NotNull
    String userLocationText();
}
