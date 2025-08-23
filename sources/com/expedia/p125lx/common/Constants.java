package com.expedia.p125lx.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Constants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/lx/common/Constants;", "", "<init>", "()V", "ARG_SEARCH_PARAMS", "", "LX_REVIEWS_LINK_NAME", "LX_REVIEWS_FILTER_RFRR_PREFIX", "LX_REVIEWS_FILTER_NEGATIVE", "LX_REVIEWS_FILTER_NEGATIVE_RFRR_ID", "LX_REVIEWS_FILTER_POSITIVE", "LX_REVIEWS_FILTER_POSITIVE_RFRR_ID", "LX_REVIEWS_FILTER_RECENT_RFRR_ID", "LX_REVIEWS_PAGE_NAME", "ACTIVITY_LOCATION", "MEETING_LOCATION", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class Constants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTIVITY_LOCATION = "Activity Location";

    @NotNull
    public static final String ARG_SEARCH_PARAMS = "ARG_ACTIVITY_SEARCH_PARAMS";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String LX_REVIEWS_FILTER_NEGATIVE = "REVIEWS_SORT_LOWEST_TO_HIGHEST_RATED";

    @NotNull
    public static final String LX_REVIEWS_FILTER_NEGATIVE_RFRR_ID = "LX.IS.Review.SortComments.negativeRating";

    @NotNull
    public static final String LX_REVIEWS_FILTER_POSITIVE = "REVIEWS_SORT_HIGHEST_TO_LOWEST_RATED";

    @NotNull
    public static final String LX_REVIEWS_FILTER_POSITIVE_RFRR_ID = "LX.IS.Review.SortComments.positiveRating";

    @NotNull
    public static final String LX_REVIEWS_FILTER_RECENT_RFRR_ID = "LX.IS.Review.SortComments.newest";

    @NotNull
    public static final String LX_REVIEWS_FILTER_RFRR_PREFIX = "LX.IS.Review.SortComments.";

    @NotNull
    public static final String LX_REVIEWS_LINK_NAME = "LX Reviews";

    @NotNull
    public static final String LX_REVIEWS_PAGE_NAME = "App.LX.Reviews";

    @NotNull
    public static final String MEETING_LOCATION = "Meeting Location";

    private Constants() {
    }
}
