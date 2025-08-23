package com.expedia.bookings.navigation;

import android.app.Activity;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.SearchParamsInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/navigation/LXLauncherImpl;", "Lcom/expedia/bookings/navigation/LXLauncher;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "value", "Lcom/expedia/lx/common/LXNavigator;", "lxNavigator", "getLxNavigator", "()Lcom/expedia/lx/common/LXNavigator;", "setLxNavigator", "(Lcom/expedia/lx/common/LXNavigator;)V", "startLXSearch", "", "searchParams", "Lcom/expedia/lx/common/SearchParamsInfo;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXLauncherImpl implements LXLauncher {
    public static final int $stable = 8;

    @NotNull
    private final Activity activity;
    public LXNavigator lxNavigator;

    public LXLauncherImpl(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @NotNull
    public final LXNavigator getLxNavigator() {
        LXNavigator lXNavigator = this.lxNavigator;
        if (lXNavigator != null) {
            return lXNavigator;
        }
        Intrinsics.m123828w("lxNavigator");
        return null;
    }

    public final void setLxNavigator(@NotNull LXNavigator lXNavigator) {
        Intrinsics.checkNotNullParameter(lXNavigator, "<set-?>");
        this.lxNavigator = lXNavigator;
    }

    @Override // com.expedia.bookings.navigation.LXLauncher
    public void startLXSearch(@NotNull SearchParamsInfo searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        LXNavigator.DefaultImpls.goToActivities$default(getLxNavigator(), this.activity, searchParams, false, false, 0, 24, null);
    }
}
