package com.expedia.profile.settings;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.profile.common.NavEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SettingsActivityViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsActivityViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Law3/e0;", "Lcom/expedia/profile/common/NavEvent;", "getStateFlow", "()Law3/e0;", "", "navConsumed", "_navState", "Law3/e0;", "Law3/s0;", "navState", "Law3/s0;", "getNavState", "()Law3/s0;", "", "shouldRefresh", "getShouldRefresh", "setShouldRefresh", "(Law3/e0;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SettingsActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<NavEvent> _navState;

    @NotNull
    private final InterfaceC5625s0<NavEvent> navState;

    @NotNull
    private InterfaceC5597e0<Boolean> shouldRefresh;

    public SettingsActivityViewModel() {
        InterfaceC5597e0<NavEvent> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._navState = interfaceC5597e0M25784a;
        this.navState = interfaceC5597e0M25784a;
        this.shouldRefresh = C5629u0.m25784a(Boolean.FALSE);
    }

    @NotNull
    public final InterfaceC5625s0<NavEvent> getNavState() {
        return this.navState;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getShouldRefresh() {
        return this.shouldRefresh;
    }

    @NotNull
    public final InterfaceC5597e0<NavEvent> getStateFlow() {
        return this._navState;
    }

    public final void navConsumed() {
        this._navState.setValue(null);
    }

    public final void setShouldRefresh(@NotNull InterfaceC5597e0<Boolean> interfaceC5597e0) {
        Intrinsics.checkNotNullParameter(interfaceC5597e0, "<set-?>");
        this.shouldRefresh = interfaceC5597e0;
    }
}
