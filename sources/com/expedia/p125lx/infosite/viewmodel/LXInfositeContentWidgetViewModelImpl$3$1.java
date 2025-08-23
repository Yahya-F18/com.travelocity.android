package com.expedia.p125lx.infosite.viewmodel;

import kotlin.Metadata;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: LXInfositeContentWidgetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\t\u001a\n \u0003*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"com/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModelImpl$3$1", "", "Lsk/i$b;", "kotlin.jvm.PlatformType", "activityInfo", "Lsk/i$b;", "getActivityInfo", "()Lsk/i$b;", "Lmf/c$a;", "activityReviews", "Lmf/c$a;", "getActivityReviews", "()Lmf/c$a;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXInfositeContentWidgetViewModelImpl$3$1 {
    private final AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo;
    private final AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews activityReviews;

    public LXInfositeContentWidgetViewModelImpl$3$1(AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo, AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews activityReviews) {
        this.activityInfo = activityInfo;
        this.activityReviews = activityReviews;
    }

    public final AndroidActivityDetailsActivityInfoQuery.ActivityInfo getActivityInfo() {
        return this.activityInfo;
    }

    public final AndroidActivityDetailsActivityReviewsSummaryQuery.ActivityReviews getActivityReviews() {
        return this.activityReviews;
    }
}
