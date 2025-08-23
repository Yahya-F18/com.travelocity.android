package com.expedia.bookings.launch.p080vm;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTabViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "", "tabText", "", "iconDrawable", "", "<init>", "(Ljava/lang/String;I)V", "getTabText", "()Ljava/lang/String;", "getIconDrawable", "()I", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class LaunchTabViewModel {
    public static final int $stable = 0;
    private final int iconDrawable;

    @NotNull
    private final String tabText;

    public LaunchTabViewModel(@NotNull String tabText, int i14) {
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        this.tabText = tabText;
        this.iconDrawable = i14;
    }

    public final int getIconDrawable() {
        return this.iconDrawable;
    }

    @NotNull
    public final String getTabText() {
        return this.tabText;
    }
}
