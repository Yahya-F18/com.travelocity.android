package com.expedia.bookings.launch;

import android.content.Context;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.launch.widget.LaunchCommunicationCenterTabView;
import com.expedia.bookings.launch.widget.LaunchDiscoverTabView;
import com.expedia.bookings.launch.widget.LaunchTabView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTabViewBuilder.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchTabViewBuilder;", "", "<init>", "()V", "buildLaunchTabView", "Lcom/expedia/bookings/launch/widget/LaunchTabView;", "context", "Landroid/content/Context;", "buildLaunchAccountTabView", "buildLaunchCommunicationCenterTabView", "Lcom/expedia/bookings/launch/widget/LaunchCommunicationCenterTabView;", "buildLaunchDiscoverTabView", "Lcom/expedia/bookings/launch/widget/LaunchDiscoverTabView;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchTabViewBuilder {
    public static final int $stable = 0;

    @NotNull
    public final LaunchTabView buildLaunchAccountTabView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LaunchTabView(context);
    }

    @NotNull
    public final LaunchCommunicationCenterTabView buildLaunchCommunicationCenterTabView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LaunchCommunicationCenterTabView(context);
    }

    @NotNull
    public final LaunchDiscoverTabView buildLaunchDiscoverTabView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LaunchDiscoverTabView(context);
    }

    @NotNull
    public final LaunchTabView buildLaunchTabView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LaunchTabView(context);
    }
}
