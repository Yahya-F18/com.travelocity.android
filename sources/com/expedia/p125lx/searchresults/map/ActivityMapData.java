package com.expedia.p125lx.searchresults.map;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityMapData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/lx/searchresults/map/ActivityMapData;", "", "activity", "", "Lcom/expedia/lx/searchresults/map/ActivityItem;", "<init>", "(Ljava/util/List;)V", "getActivity", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ActivityMapData {
    public static final int $stable = 8;

    @NotNull
    private final List<ActivityItem> activity;

    public ActivityMapData(@NotNull List<ActivityItem> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityMapData copy$default(ActivityMapData activityMapData, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = activityMapData.activity;
        }
        return activityMapData.copy(list);
    }

    @NotNull
    public final List<ActivityItem> component1() {
        return this.activity;
    }

    @NotNull
    public final ActivityMapData copy(@NotNull List<ActivityItem> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new ActivityMapData(activity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ActivityMapData) && Intrinsics.m123810e(this.activity, ((ActivityMapData) other).activity);
    }

    @NotNull
    public final List<ActivityItem> getActivity() {
        return this.activity;
    }

    public int hashCode() {
        return this.activity.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityMapData(activity=" + this.activity + ")";
    }
}
