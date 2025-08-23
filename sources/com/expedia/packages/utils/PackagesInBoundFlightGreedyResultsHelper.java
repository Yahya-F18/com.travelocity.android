package com.expedia.packages.utils;

import androidx.view.C4103j0;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesInBoundFlightGreedyResultsHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/utils/PackagesInBoundFlightGreedyResultsHelper;", "", "<init>", "()V", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "liveData", "Landroidx/lifecycle/j0;", "getLiveData", "()Landroidx/lifecycle/j0;", "setLiveData", "(Landroidx/lifecycle/j0;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesInBoundFlightGreedyResultsHelper {

    @NotNull
    public static final PackagesInBoundFlightGreedyResultsHelper INSTANCE = new PackagesInBoundFlightGreedyResultsHelper();

    @NotNull
    private static C4103j0<MultiItemSessionInfo> liveData = new C4103j0<>();
    public static final int $stable = 8;

    private PackagesInBoundFlightGreedyResultsHelper() {
    }

    @NotNull
    public final C4103j0<MultiItemSessionInfo> getLiveData() {
        return liveData;
    }

    public final void setLiveData(@NotNull C4103j0<MultiItemSessionInfo> c4103j0) {
        Intrinsics.checkNotNullParameter(c4103j0, "<set-?>");
        liveData = c4103j0;
    }
}
