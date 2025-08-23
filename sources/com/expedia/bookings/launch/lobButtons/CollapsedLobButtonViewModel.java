package com.expedia.bookings.launch.lobButtons;

import com.expedia.bookings.data.LobInfo;
import com.expedia.legacy.utils.PackageTitleProvider;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollapsedLobButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/launch/lobButtons/CollapsedLobButtonViewModel;", "", "lobInfo", "Lcom/expedia/bookings/data/LobInfo;", "isLobEnabled", "", "packageTitleProvider", "Lcom/expedia/legacy/utils/PackageTitleProvider;", "<init>", "(Lcom/expedia/bookings/data/LobInfo;ZLcom/expedia/legacy/utils/PackageTitleProvider;)V", "()Z", "iconRes", "", "getIconRes", "()I", "labelRes", "getLabelRes", "iconColorRes", "getIconColorRes", "iconAlpha", "", "getIconAlpha", "()F", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CollapsedLobButtonViewModel {
    public static final int $stable = 0;
    private final float iconAlpha;
    private final int iconColorRes;
    private final int iconRes;
    private final boolean isLobEnabled;
    private final int labelRes;

    public CollapsedLobButtonViewModel(@NotNull LobInfo lobInfo, boolean z14, @NotNull PackageTitleProvider packageTitleProvider) {
        Intrinsics.checkNotNullParameter(lobInfo, "lobInfo");
        Intrinsics.checkNotNullParameter(packageTitleProvider, "packageTitleProvider");
        this.isLobEnabled = z14;
        this.iconRes = lobInfo.getIconRes();
        this.labelRes = lobInfo.getLabelRes(packageTitleProvider);
        this.iconColorRes = z14 ? C18515R.color.global_navigation__app_nav__icon__fill_color : LobInfo.INSTANCE.getDisabledColorRes();
        this.iconAlpha = z14 ? 1.0f : 0.25f;
    }

    public final float getIconAlpha() {
        return this.iconAlpha;
    }

    public final int getIconColorRes() {
        return this.iconColorRes;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getLabelRes() {
        return this.labelRes;
    }

    /* renamed from: isLobEnabled, reason: from getter */
    public final boolean getIsLobEnabled() {
        return this.isLobEnabled;
    }
}
